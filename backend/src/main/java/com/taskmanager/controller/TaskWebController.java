package com.taskmanager.controller;

import com.taskmanager.model.Role;
import com.taskmanager.model.Task;
import com.taskmanager.model.User;
import com.taskmanager.service.TaskService;
import com.taskmanager.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskWebController {

    @Autowired
    private TaskService taskService;

    @Autowired
    private UserService userService;

    private User getLoggedInUser(HttpSession session) {
        return (User) session.getAttribute("loggedInUser");
    }

    @GetMapping("/create")
    public String showCreateTaskForm(HttpSession session, Model model) {
        User loggedIn = getLoggedInUser(session);
        if (loggedIn == null) return "redirect:/login";
        if (loggedIn.getRole() == Role.TEAM_MEMBER) return "access-denied";
        
        model.addAttribute("task", new Task());
        model.addAttribute("users", userService.findAll());
        return "create_task";
    }

    @PostMapping("/create")
    public String createTask(@ModelAttribute Task task, HttpSession session, Model model) {
        User loggedIn = getLoggedInUser(session);
        if (loggedIn == null) return "redirect:/login";
        if (loggedIn.getRole() == Role.TEAM_MEMBER) return "access-denied";
        
        try {
            taskService.save(task);
            model.addAttribute("success", "Task created successfully!");
        } catch (Exception e) {
            model.addAttribute("error", "Failed to create task");
        }
        
        model.addAttribute("users", userService.findAll());
        return "create_task";
    }

    @GetMapping("/list")
    public String listTasks(@RequestParam(required = false) String status, 
                            @RequestParam(required = false) Long assigneeId,
                            HttpSession session, Model model) {
        User loggedIn = getLoggedInUser(session);
        if (loggedIn == null) return "redirect:/login";

        List<Task> tasks;
        
        if (loggedIn.getRole() == Role.TEAM_MEMBER) {
            if (status != null && !status.isEmpty()) {
                tasks = taskService.findByAssignee(loggedIn).stream()
                                   .filter(t -> t.getStatus().equalsIgnoreCase(status))
                                   .toList();
            } else {
                tasks = taskService.findByAssignee(loggedIn);
            }
        } else {
            if (status != null && !status.isEmpty()) {
                tasks = taskService.findByStatus(status);
            } else if (assigneeId != null) {
                User assignee = userService.findById(assigneeId).orElse(null);
                tasks = assignee != null ? taskService.findByAssignee(assignee) : taskService.findAll();
            } else {
                tasks = taskService.findAll();
            }
        }

        model.addAttribute("tasks", tasks);
        model.addAttribute("users", userService.findAll());
        return "task_list";
    }

    @GetMapping("/update-status")
    public String showUpdateStatusForm(HttpSession session, Model model) {
        User loggedIn = getLoggedInUser(session);
        if (loggedIn == null) return "redirect:/login";
        
        List<Task> tasks = loggedIn.getRole() == Role.TEAM_MEMBER ? 
                           taskService.findByAssignee(loggedIn) : 
                           taskService.findAll();
                           
        model.addAttribute("tasks", tasks);
        return "update_status";
    }

    @PostMapping("/update-status")
    public String updateTaskStatus(@RequestParam Long taskId, @RequestParam String status, HttpSession session, Model model) {
        User loggedIn = getLoggedInUser(session);
        if (loggedIn == null) return "redirect:/login";

        Task task = taskService.findById(taskId).orElse(null);
        if (task != null) {
            if (loggedIn.getRole() == Role.TEAM_MEMBER && !task.getAssignee().getId().equals(loggedIn.getId())) {
                return "access-denied";
            }
            task.setStatus(status);
            taskService.save(task);
            model.addAttribute("success", "Status updated successfully!");
        } else {
            model.addAttribute("error", "Task not found");
        }
        
        List<Task> tasks = loggedIn.getRole() == Role.TEAM_MEMBER ? 
                           taskService.findByAssignee(loggedIn) : 
                           taskService.findAll();
        model.addAttribute("tasks", tasks);
        return "update_status";
    }
}
