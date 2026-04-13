package com.taskmanager.service;

import com.taskmanager.model.Task;
import com.taskmanager.model.User;
import com.taskmanager.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@SuppressWarnings("null")
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    public Task save(Task task) {
        return taskRepository.save(task);
    }

    public Optional<Task> findById(Long id) {
        return taskRepository.findById(id);
    }

    public void deleteById(Long id) {
        taskRepository.deleteById(id);
    }

    public List<Task> findByAssignee(User assignee) {
        return taskRepository.findByAssignee(assignee);
    }
    
    public List<Task> findByStatus(String status) {
        return taskRepository.findByStatus(status);
    }

    public long countAll() {
        return taskRepository.count();
    }

    public long countByStatus(String status) {
        return taskRepository.countByStatus(status);
    }

    public long countByAssigneeAndStatus(User assignee, String status) {
        return taskRepository.countByAssigneeAndStatus(assignee, status);
    }
}
