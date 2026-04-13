package com.taskmanager.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Minimal web controller — all real UI is served as static HTML (SPA).
 * This only forwards unknown paths to index.html so browser-refresh still works.
 */
@Controller
public class MainWebController {

    /** Serve the SPA entry point for the root URL */
    @GetMapping("/")
    public String home() {
        return "forward:/index.html";
    }
}

