package com.taskmanager.controller;

import com.taskmanager.model.Role;
import com.taskmanager.model.User;
import com.taskmanager.service.TaskService;
import com.taskmanager.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*") // Allow Vercel frontend to call this
public class DashboardController {

    @Autowired
    private TaskService taskService;
    
    @Autowired
    private UserService userService;

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> dashboard(@RequestParam Long userId) {
        Optional<User> optionalUser = userService.findById(userId);
        if (optionalUser.isEmpty()) {
            return ResponseEntity.status(401).build();
        }
        
        User loggedInUser = optionalUser.get();
        Map<String, Object> stats = new HashMap<>();

        long totalTasks;
        long pendingTasks;
        long completedTasks;

        if (loggedInUser.getRole() == Role.TEAM_MEMBER) {
            totalTasks = taskService.findByAssignee(loggedInUser).size();
            pendingTasks = taskService.countByAssigneeAndStatus(loggedInUser, "Pending");
            completedTasks = taskService.countByAssigneeAndStatus(loggedInUser, "Completed");
        } else {
            totalTasks = taskService.countAll();
            pendingTasks = taskService.countByStatus("Pending");
            completedTasks = taskService.countByStatus("Completed");
            stats.put("teamMembers", userService.findAll());
        }

        stats.put("totalTasks", totalTasks);
        stats.put("pendingTasks", pendingTasks);
        stats.put("completedTasks", completedTasks);
        stats.put("user", loggedInUser);

        return ResponseEntity.ok(stats);
    }
}
