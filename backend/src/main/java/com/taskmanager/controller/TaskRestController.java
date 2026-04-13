package com.taskmanager.controller;

import com.taskmanager.model.Task;
import com.taskmanager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*") // Allow requests from Vercel frontend
public class TaskRestController {

    @Autowired
    private TaskService taskService;

    // GET /tasks - List tasks
    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.findAll();
    }

    // POST /tasks - Create task
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        Task createdTask = taskService.save(task);
        return ResponseEntity.ok(createdTask);
    }

    // PUT /tasks/{id} - Update status
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTaskStatus(@PathVariable Long id, @RequestBody Task updatedInfo) {
        return taskService.findById(id).map(task -> {
            if (updatedInfo.getStatus() != null) {
                task.setStatus(updatedInfo.getStatus());
            }
            if (updatedInfo.getName() != null) {
                task.setName(updatedInfo.getName());
            }
            if (updatedInfo.getDescription() != null) {
                task.setDescription(updatedInfo.getDescription());
            }
            if (updatedInfo.getDueDate() != null) {
                task.setDueDate(updatedInfo.getDueDate());
            }
            if (updatedInfo.getPriority() != null) {
                task.setPriority(updatedInfo.getPriority());
            }
            if (updatedInfo.getAssignee() != null) {
                task.setAssignee(updatedInfo.getAssignee());
            }
            return ResponseEntity.ok(taskService.save(task));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE /tasks/{id} - Delete task
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        if (taskService.findById(id).isPresent()) {
            taskService.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
