package com.tm.login.email;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendOtp(String email, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("vinaynukala65@gmail.com");
        message.setTo(email);
        message.setSubject("Login OTP Verification");
        message.setText("Your OTP is: " + otp + "\nThis OTP is valid for 5 minutes.");

        mailSender.send(message);
    }
}