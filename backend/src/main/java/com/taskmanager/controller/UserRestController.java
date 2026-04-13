package com.taskmanager.controller;

import com.taskmanager.model.User;
import com.taskmanager.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserRestController {

    @Autowired
    private UserService userService;

    // GET /api/users — list all users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.findAll();
    }

    // GET /api/users/{id}
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        Optional<User> u = userService.findById(id);
        return u.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // PUT /api/users/{id} — update user
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateUser(@PathVariable Long id, @RequestBody Map<String, String> payload) {
        Map<String, Object> response = new HashMap<>();
        Optional<User> opt = userService.findById(id);
        if (opt.isEmpty()) {
            response.put("success", false);
            response.put("message", "User not found");
            return ResponseEntity.status(404).body(response);
        }
        User user = opt.get();
        if (payload.containsKey("username"))   user.setUsername(payload.get("username"));
        if (payload.containsKey("name"))       user.setName(payload.get("name"));
        if (payload.containsKey("department")) user.setDepartment(payload.get("department"));
        if (payload.containsKey("password") && !payload.get("password").isBlank()) user.setPassword(payload.get("password"));
        if (payload.containsKey("email"))      user.setEmail(payload.get("email"));
        if (payload.containsKey("role")) {
            try { user.setRole(com.taskmanager.model.Role.valueOf(payload.get("role").toUpperCase())); }
            catch (IllegalArgumentException ignored) {}
        }
        User saved = userService.save(user);
        response.put("success", true);
        response.put("user", saved);
        return ResponseEntity.ok(response);
    }

    // DELETE /api/users/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteUser(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        if (userService.findById(id).isEmpty()) {
            response.put("success", false);
            response.put("message", "User not found");
            return ResponseEntity.status(404).body(response);
        }
        userService.deleteById(id);
        response.put("success", true);
        return ResponseEntity.ok(response);
    }
}
