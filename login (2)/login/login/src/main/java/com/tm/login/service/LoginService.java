//package com.tm.login.service;
//import com.tm.login.dto.LoginDto;
//import org.springframework.stereotype.Service;
//
//@Service
//public class LoginService {
//
//    public void login(LoginDto loginDto){
//
//    }
//}

package com.tm.login.service;

import com.tm.login.dto.LoginDto;
import com.tm.login.email.EmailService;
import com.tm.login.entity.LoginEntity;
import com.tm.login.repository.LoginRepository;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class LoginService {

    private final LoginRepository loginRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    public String register(LoginEntity loginEntity) {
        if (loginEntity.getPasswordHash() == null || loginEntity.getPasswordHash().isBlank()) {
            return "Password is required";
        }

        loginEntity.setPasswordHash(passwordEncoder.encode(loginEntity.getPasswordHash()));
        loginRepository.save(loginEntity);
        return "User Registered Successfully";
    }

    public String authenticate(LoginDto dto, HttpSession session) {
        if (dto.getEmail() == null || dto.getEmail().isBlank()) {
            return "Email is required";
        }
        if (dto.getPassword() == null || dto.getPassword().isBlank()) {
            return "Password is required";
        }

        String email = dto.getEmail().trim().toLowerCase();
        Optional<LoginEntity> optionalUser = loginRepository.findByEmail(email);

        if (optionalUser.isEmpty()) {
            return "User Not Found";
        }

        LoginEntity user = optionalUser.get();
        boolean validPassword = passwordEncoder.matches(dto.getPassword(), user.getPasswordHash());

        if (!validPassword) {
            return "Invalid Password";
        }

        String otp = String.format("%06d", 100000 + new Random().nextInt(900000));
        long expiry = System.currentTimeMillis() + 300000;

        session.setAttribute("otp", otp);
        session.setAttribute("user", user);
        session.setAttribute("expiry", expiry);

        emailService.sendOtp(user.getEmail(), otp);
        return "OTP Sent Successfully";
    }

    public LoginEntity verifyOtp(LoginDto dto, HttpSession session) {
        String storedOtp = (String) session.getAttribute("otp");
        Long expiry = (Long) session.getAttribute("expiry");
        LoginEntity user = (LoginEntity) session.getAttribute("user");

        if (storedOtp == null || expiry == null || user == null) {
            return null;
        }

        if (System.currentTimeMillis() > expiry) {
            session.removeAttribute("otp");
            session.removeAttribute("expiry");
            session.removeAttribute("user");
            return null;
        }

        if (!storedOtp.equals(dto.getOtp())) {
            return null;
        }

        session.setAttribute("authenticated", true);
        session.removeAttribute("otp");
        session.removeAttribute("expiry");
        session.removeAttribute("user");

        user.setRecentLoginTime(LocalDateTime.now());
        return loginRepository.save(user);
    }
}