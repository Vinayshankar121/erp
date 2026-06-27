//package com.tm.login.contoller;
//
//import com.tm.login.dto.LoginDto;
//import com.tm.login.service.LoginService;
//import jakarta.servlet.http.HttpSession;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//import lombok.AllArgsConstructor;
//@RestController
//@RequestMapping("/login")
//@AllArgsConstructor
//
//
//public class LoginController {
//
//    private LoginService loginService;
//    @PostMapping
//    public void login(@RequestBody LoginDto loginDto, HttpSession httpSession){
//
//        loginService.login(loginDto);
//    }
//}


package com.tm.login.controller;

import com.tm.login.dto.LoginDto;
import com.tm.login.entity.LoginEntity;
import com.tm.login.service.LoginService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody LoginEntity loginEntity) {
        return ResponseEntity.ok(loginService.register(loginEntity));
    }

    @PostMapping("/authenticate")
    public ResponseEntity<String> authenticate(@RequestBody LoginDto dto, HttpSession session) {
        return ResponseEntity.ok(loginService.authenticate(dto, session));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestBody LoginDto dto, HttpSession session) {
        LoginEntity user = loginService.verifyOtp(dto, session);
        if (user == null) {
            return ResponseEntity.badRequest().body("Invalid or expired OTP");
        }
        return ResponseEntity.ok(user);
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.ok("Logout successful");
    }
}