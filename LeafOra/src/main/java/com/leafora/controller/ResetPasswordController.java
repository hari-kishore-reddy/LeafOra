package com.leafora.controller;

import com.leafora.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class ResetPasswordController {

    private final UserService userService;

    public ResetPasswordController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/ResetPassword")
    public ResponseEntity<Map<String, String>> resetPassword(
            @RequestParam("identifier") String identifier,
            @RequestParam("newPassword") String newPassword,
            @RequestParam("confirmPassword") String confirmPassword) {

        identifier = identifier.trim();

        if (identifier.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty())
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "All fields are required."));

        if (!newPassword.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?]).{8,}$"))
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Password must have 8+ chars with uppercase, lowercase, number & special character."));

        if (!newPassword.equals(confirmPassword))
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Passwords do not match."));

        if (userService.updatePassword(identifier, newPassword))
            return ResponseEntity.ok(Map.of("status", "success", "message", "Password reset successful! Redirecting to login..."));

        return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Failed to reset password."));
    }
}
