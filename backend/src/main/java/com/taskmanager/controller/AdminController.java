package com.taskmanager.controller;

import com.taskmanager.model.Role;
import com.taskmanager.model.User;
import com.taskmanager.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    // --- User Management ---
    @GetMapping("/users")
    public String loadUsers(HttpSession session, Model model) {
        if (!isAdmin(session)) return "redirect:/dashboard";

        model.addAttribute("users", userService.findAll());
        model.addAttribute("userForm", new User());
        return "admin";
    }

    @PostMapping("/users/save")
    public String saveUser(@ModelAttribute User userForm, HttpSession session, Model model) {
        if (!isAdmin(session)) return "redirect:/dashboard";

        try {
            if (userForm.getId() == null && userService.existsByUsername(userForm.getUsername())) {
                model.addAttribute("error", "Username already exists!");
            } else {
                userService.save(userForm);
                model.addAttribute("success", "User saved successfully!");
            }
        } catch (Exception e) {
            model.addAttribute("error", "Error saving user.");
        }

        model.addAttribute("users", userService.findAll());
        model.addAttribute("userForm", new User()); // reset form
        return "admin";
    }

    @GetMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id, HttpSession session) {
        if (!isAdmin(session)) return "redirect:/dashboard";
        
        userService.deleteById(id);
        return "redirect:/admin/users";
    }

    // --- Team Monitoring ---
    @GetMapping("/team-monitoring")
    public String teamMonitoring(HttpSession session, Model model) {
        User loggedIn = (User) session.getAttribute("loggedInUser");
        if (loggedIn == null) return "redirect:/login";

        if (loggedIn.getRole() == Role.TEAM_MEMBER) {
            return "access-denied";
        }

        // Create a custom DTO or structure to hold stats per user.
        // For simplicity with JSPs, we could just pass users and they call a RestAPI or we pass a Map.
        // Doing the REST API for team monitoring as requested in prompt.
        // Here we just render the page.
        model.addAttribute("users", userService.findAll());
        return "team_monitoring";
    }

    private boolean isAdmin(HttpSession session) {
        User loggedIn = (User) session.getAttribute("loggedInUser");
        return loggedIn != null && loggedIn.getRole() == Role.ADMIN;
    }
}
