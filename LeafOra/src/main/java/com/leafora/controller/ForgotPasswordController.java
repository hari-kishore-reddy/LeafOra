package com.leafora.controller;

import com.leafora.model.User;
import com.leafora.service.EmailService;
import com.leafora.service.UserService;
import com.leafora.util.OTPGenerator;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
public class ForgotPasswordController {

    private final UserService userService;
    private final OTPGenerator otpGenerator;
    private final EmailService emailService;

    public ForgotPasswordController(UserService userService, OTPGenerator otpGenerator, EmailService emailService) {
        this.userService = userService;
        this.otpGenerator = otpGenerator;
        this.emailService = emailService;
    }

    @PostMapping("/ForgotPassword")
    public ResponseEntity<Map<String, String>> forgotPassword(@RequestParam("identifier") String identifier) {
        identifier = identifier.trim();
        if (identifier.isEmpty())
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Enter your email or mobile number."));

        Optional<User> userOpt = userService.findByIdentifier(identifier);
        if (userOpt.isEmpty())
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "No account found with this email or mobile number."));

        String otp = otpGenerator.generateOTP(identifier);
        emailService.sendOtpEmail(userOpt.get().getEmail(), otp, "password reset");
        return ResponseEntity.ok(Map.of("status", "success", "message", "OTP sent to your email!", "identifier", identifier));
    }
}
