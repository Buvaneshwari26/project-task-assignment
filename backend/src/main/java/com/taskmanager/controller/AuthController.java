package com.taskmanager.controller;

import com.taskmanager.model.Role;
import com.taskmanager.model.User;
import com.taskmanager.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*") // Allow Vercel frontend to call this
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        User user = userService.authenticate(username, password);
        Map<String, Object> response = new HashMap<>();

        if (user != null) {
            response.put("success", true);
            response.put("user", user);
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "Invalid username or password");
            return ResponseEntity.status(401).body(response);
        }
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> register(@RequestBody Map<String, String> payload) {
        Map<String, Object> response = new HashMap<>();
        try {
            String username = payload.get("username");
            String password = payload.get("password");
            String email    = payload.getOrDefault("email", "");
            String roleStr  = payload.getOrDefault("role", "TEAM_MEMBER");

            // Check duplicate username
            if (userService.findByUsername(username) != null) {
                response.put("success", false);
                response.put("message", "Username already exists");
                return ResponseEntity.status(409).body(response);
            }

            User newUser = new User();
            newUser.setUsername(username);
            newUser.setPassword(password);
            newUser.setEmail(email);
            newUser.setName(payload.getOrDefault("name", username));
            newUser.setDepartment(payload.getOrDefault("department", ""));
            try {
                newUser.setRole(Role.valueOf(roleStr.toUpperCase()));
            } catch (IllegalArgumentException ex) {
                newUser.setRole(Role.TEAM_MEMBER);
            }

            User saved = userService.save(newUser);
            response.put("success", true);
            response.put("user", saved);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Registration failed: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}
