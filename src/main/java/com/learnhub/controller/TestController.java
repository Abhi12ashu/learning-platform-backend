package com.learnhub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
@RestController
public class TestController {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;

    // SUPER SIMPLE endpoint - just return hardcoded JSON
    @GetMapping("/test")
    public Map<String, String> test() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "✅ Backend is WORKING!");
        response.put("status", "success");
        response.put("timestamp", String.valueOf(System.currentTimeMillis()));
        return response;
    }

    // Even simpler - no database dependency
    @GetMapping("/simple")
    public Map<String, String> simple() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "✅ Simple endpoint working!");
        response.put("status", "success");
        return response;
    }

    // Database test - with error handling
    @GetMapping("/db")
    public Map<String, Object> testDatabase() {
        Map<String, Object> response = new HashMap<>();
        try {
            String result = jdbcTemplate.queryForObject("SELECT NOW()", String.class);
            response.put("status", "success");
            response.put("database_time", result);
            response.put("message", "✅ Database connected!");
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "❌ Database error: " + e.getMessage());
        }
        return response;
    }
}