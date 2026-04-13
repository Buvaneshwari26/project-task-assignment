package com.taskmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class TaskAssignmentApplication extends SpringBootServletInitializer {

    // Required for JSP deployment in embedded Tomcat
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(TaskAssignmentApplication.class);
    }

    public static void main(String[] args) {
        SpringApplication.run(TaskAssignmentApplication.class, args);
    }
}
