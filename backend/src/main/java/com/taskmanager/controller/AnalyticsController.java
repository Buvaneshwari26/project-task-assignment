package com.taskmanager.controller;

import com.taskmanager.model.Role;
import com.taskmanager.model.Task;
import com.taskmanager.model.User;
import com.taskmanager.service.TaskService;
import com.taskmanager.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/analytics")
@CrossOrigin(origins = "*")
public class AnalyticsController {

    @Autowired private TaskService taskService;
    @Autowired private UserService userService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAnalytics() {
        Map<String, Object> data = new LinkedHashMap<>();

        List<Task> allTasks  = taskService.findAll();
        List<User> allUsers  = userService.findAll();

        long total     = allTasks.size();
        long pending   = allTasks.stream().filter(t -> "Pending".equals(t.getStatus())).count();
        long inProgress= allTasks.stream().filter(t -> "In Progress".equals(t.getStatus())).count();
        long completed = allTasks.stream().filter(t -> "Completed".equals(t.getStatus())).count();

        long admins    = allUsers.stream().filter(u -> u.getRole() == Role.ADMIN).count();
        long managers  = allUsers.stream().filter(u -> u.getRole() == Role.MANAGER).count();
        long members   = allUsers.stream().filter(u -> u.getRole() == Role.TEAM_MEMBER).count();

        data.put("totalTasks",     total);
        data.put("pendingTasks",   pending);
        data.put("inProgressTasks",inProgress);
        data.put("completedTasks", completed);
        data.put("completionRate", total > 0 ? Math.round((double) completed / total * 100) : 0);
        data.put("totalUsers",     allUsers.size());
        data.put("adminCount",     admins);
        data.put("managerCount",   managers);
        data.put("memberCount",    members);

        // Priority breakdown
        Map<String, Long> byPriority = new LinkedHashMap<>();
        byPriority.put("High",   allTasks.stream().filter(t -> "High".equals(t.getPriority())).count());
        byPriority.put("Medium", allTasks.stream().filter(t -> "Medium".equals(t.getPriority())).count());
        byPriority.put("Low",    allTasks.stream().filter(t -> "Low".equals(t.getPriority())).count());
        data.put("byPriority", byPriority);

        // Per-member stats
        List<Map<String, Object>> memberStats = allUsers.stream()
            .filter(u -> u.getRole() == Role.TEAM_MEMBER)
            .map(u -> {
                List<Task> userTasks = taskService.findByAssignee(u);
                Map<String, Object> s = new LinkedHashMap<>();
                s.put("id",         u.getId());
                s.put("name",       u.getName() != null ? u.getName() : u.getUsername());
                s.put("username",   u.getUsername());
                s.put("department", u.getDepartment());
                s.put("total",      userTasks.size());
                s.put("pending",    userTasks.stream().filter(t -> "Pending".equals(t.getStatus())).count());
                s.put("inProgress", userTasks.stream().filter(t -> "In Progress".equals(t.getStatus())).count());
                s.put("completed",  userTasks.stream().filter(t -> "Completed".equals(t.getStatus())).count());
                s.put("rate",       userTasks.isEmpty() ? 0 : Math.round((double)
                    userTasks.stream().filter(t -> "Completed".equals(t.getStatus())).count() / userTasks.size() * 100));
                return s;
            })
            .collect(Collectors.toList());
        data.put("memberStats", memberStats);

        return ResponseEntity.ok(data);
    }
}
