package com.leafora.controller;

import com.leafora.model.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class UserController {

    @GetMapping("/current-user")
    public Map<String, String> currentUser(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user != null) {
            return Map.of("name", user.getFullName());
        }
        return Map.of("name", "Guest");
    }
}
