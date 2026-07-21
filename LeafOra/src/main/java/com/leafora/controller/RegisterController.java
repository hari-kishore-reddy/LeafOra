package com.leafora.controller;

import com.leafora.model.User;
import com.leafora.service.EmailService;
import com.leafora.service.UserService;
import com.leafora.util.OTPGenerator;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class RegisterController {

    private final UserService userService;
    private final OTPGenerator otpGenerator;
    private final EmailService emailService;

    public RegisterController(UserService userService, OTPGenerator otpGenerator, EmailService emailService) {
        this.userService = userService;
        this.otpGenerator = otpGenerator;
        this.emailService = emailService;
    }

    @PostMapping("/SendRegisterOtp")
    public ResponseEntity<Map<String, String>> sendRegisterOtp(@RequestParam("email") String email) {
        email = email.trim();

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Invalid email format."));

        if (userService.emailExists(email))
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "This email is already registered."));

        String otp = otpGenerator.generateOTP(email);
        emailService.sendOtpEmail(email, otp, "registration");
        return ResponseEntity.ok(Map.of("status", "success", "message", "OTP sent to your email!"));
    }

    @PostMapping("/Register")
    public ResponseEntity<Map<String, String>> register(
            @RequestParam("fullName") String fullName,
            @RequestParam("email") String email,
            @RequestParam("mobile") String mobile,
            @RequestParam("password") String password,
            @RequestParam("confirmPassword") String confirmPassword,
            @RequestParam("otp") String otp) {

        fullName = fullName.trim();
        email = email.trim();
        mobile = mobile.trim();
        otp = otp.trim();

        if (fullName.isEmpty() || email.isEmpty() || mobile.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || otp.isEmpty())
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "All fields are required."));

        if (fullName.length() < 3 || fullName.length() > 100)
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Name must be between 3 and 100 characters."));

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$"))
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Invalid email format."));

        if (!mobile.matches("^\\d{10}$"))
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Mobile must contain exactly 10 digits."));

        if (!password.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?]).{8,}$"))
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Password must have 8+ chars with uppercase, lowercase, number & special character."));

        if (!password.equals(confirmPassword))
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Passwords do not match."));

        if (userService.emailExists(email))
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "This email is already registered."));

        if (userService.mobileExists(mobile))
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "This mobile number is already registered."));

        if (!otpGenerator.verifyOTP(email, otp))
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Invalid or expired OTP. Request a new one."));

        User user = new User();
        user.setFullName(fullName);
        user.setEmail(email);
        user.setMobile(mobile);
        user.setPassword(password);
        userService.registerUser(user);

        return ResponseEntity.ok(Map.of("status", "success", "message", "Registration successful! Redirecting to login..."));
    }
}
