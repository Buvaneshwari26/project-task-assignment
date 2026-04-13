package com.taskmanager.config;

import com.taskmanager.model.User;
import com.taskmanager.model.Role;
import com.taskmanager.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner loadData(UserService userService) {
        return args -> {
            if (!userService.existsByUsername("admin")) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword("admin"); // Extremely insecure, only for demo purposes!
                admin.setRole(Role.ADMIN);
                userService.save(admin);
                
                System.out.println("Created default admin user: admin/admin");
            }
        };
    }
}
