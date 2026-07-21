package com.leafora.controller;

import com.leafora.model.User;
import com.leafora.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class ChangePasswordController {

    private final UserService userService;

    public ChangePasswordController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/ChangePassword")
    public ResponseEntity<Map<String, String>> changePassword(
            @RequestParam("currentPassword") String currentPassword,
            @RequestParam("newPassword") String newPassword,
            @RequestParam("confirmPassword") String confirmPassword,
            HttpSession session) {

        User currentUser = (User) session.getAttribute("user");
        if (currentUser == null)
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Please login first."));

        if (currentPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty())
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "All fields are required."));

        if (!newPassword.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?]).{8,}$"))
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "New password must have 8+ chars with uppercase, lowercase, number & special character."));

        if (newPassword.equals(currentPassword))
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "New password must be different from current password."));

        if (!newPassword.equals(confirmPassword))
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Passwords do not match."));

        String identifier = currentUser.getEmail();
        if (!userService.verifyCurrentPassword(identifier, currentPassword))
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Current password is incorrect."));

        userService.updatePassword(identifier, newPassword);
        return ResponseEntity.ok(Map.of("status", "success", "message", "Password changed successfully!"));
    }
}
