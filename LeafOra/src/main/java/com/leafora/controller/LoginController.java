package com.leafora.controller;

import com.leafora.model.User;
import com.leafora.service.UserService;
import jakarta.servlet.http.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class LoginController {

    private final UserService userService;

    public LoginController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/Login")
    public ResponseEntity<Map<String, String>> login(
            @RequestParam("identifier") String identifier,
            @RequestParam("password") String password,
            @RequestParam(value = "rememberMe", defaultValue = "") String rememberMe,
            HttpServletRequest request,
            HttpServletResponse response) {

        identifier = identifier.trim();

        if (identifier.isEmpty() || password.isEmpty())
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Please enter your email/mobile and password."));

        User user = userService.login(identifier, password);
        if (user == null)
            return ResponseEntity.badRequest().body(Map.of("status", "error", "message", "Invalid Email/Mobile Number or Password."));

        HttpSession session = request.getSession();
        session.setAttribute("user", user);
        session.setAttribute("userId", user.getUserId());
        session.setAttribute("userName", user.getFullName());

        if ("on".equals(rememberMe)) {
            Cookie cookie = new Cookie("rememberMe", identifier);
            cookie.setMaxAge(7 * 24 * 60 * 60);
            cookie.setPath("/");
            response.addCookie(cookie);
        }

        return ResponseEntity.ok(Map.of("status", "success", "message", "Login successful!", "redirect", "home.html"));
    }
}
