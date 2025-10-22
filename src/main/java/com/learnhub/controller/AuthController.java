package com.learnhub.controller;

import com.learnhub.entity.User;
import com.learnhub.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {
    
    @Autowired
    private UserRepository userRepository;

    public AuthController() {
        System.out.println("🎯 AUTH CONTROLLER LOADED SUCCESSFULLY!");
    }

    @PostMapping("/signup")
    public ResponseEntity<Map<String, Object>> registerUser(@RequestBody Map<String, String> userData) {
        System.out.println("🚀 AUTH SIGNUP HIT!");
        System.out.println("User data: " + userData);
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Check if username already exists
            if (userRepository.existsByUsername(userData.get("username"))) {
                response.put("error", "Username is already taken");
                response.put("status", "error");
                return ResponseEntity.badRequest().body(response);
            }

            // Check if email already exists
            if (userRepository.existsByEmail(userData.get("email"))) {
                response.put("error", "Email is already in use");
                response.put("status", "error");
                return ResponseEntity.badRequest().body(response);
            }

            // Create new user
            User user = new User();
            user.setUsername(userData.get("username"));
            user.setEmail(userData.get("email"));
            user.setPassword(userData.get("password"));
            user.setFirstName(userData.get("firstName"));
            user.setLastName(userData.get("lastName"));
            user.setRole(User.Role.STUDENT);

            User savedUser = userRepository.save(user);
            System.out.println("✅ USER CREATED: " + savedUser.getUsername());

            // Success response
            response.put("message", "User registered successfully!");
            response.put("status", "success");
            response.put("user", Map.of(
                "id", savedUser.getId(),
                "username", savedUser.getUsername(),
                "email", savedUser.getEmail(),
                "firstName", savedUser.getFirstName(),
                "lastName", savedUser.getLastName()
            ));
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            System.out.println("❌ REGISTRATION ERROR: " + e.getMessage());
            response.put("error", "Registration failed: " + e.getMessage());
            response.put("status", "error");
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/signin")
    public ResponseEntity<Map<String, Object>> loginUser(@RequestBody Map<String, String> loginData) {
        System.out.println("🔐 AUTH LOGIN HIT!");
        System.out.println("Login data: " + loginData);
        
        Map<String, Object> response = new HashMap<>();
        
        String username = loginData.get("username");
        String password = loginData.get("password");
        
        if (username == null || password == null) {
            response.put("error", "Username and password are required");
            response.put("status", "error");
            return ResponseEntity.badRequest().body(response);
        }
        
        try {
            // Find user by username
            Optional<User> userOptional = userRepository.findByUsername(username);
            
            if (userOptional.isEmpty()) {
                System.out.println("❌ USER NOT FOUND: " + username);
                response.put("error", "Invalid username or password");
                response.put("status", "error");
                return ResponseEntity.badRequest().body(response);
            }
            
            User user = userOptional.get();
            
            // Check password
            if (!user.getPassword().equals(password)) {
                System.out.println("❌ INVALID PASSWORD for user: " + username);
                response.put("error", "Invalid username or password");
                response.put("status", "error");
                return ResponseEntity.badRequest().body(response);
            }
            
            System.out.println("✅ LOGIN SUCCESSFUL: " + username);
            
            // Success response with user data
            response.put("message", "Login successful!");
            response.put("status", "success");
            response.put("username", user.getUsername());
            response.put("firstName", user.getFirstName());
            response.put("lastName", user.getLastName());
            response.put("email", user.getEmail());
            response.put("role", user.getRole().toString());
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            System.out.println("❌ LOGIN ERROR: " + e.getMessage());
            response.put("error", "Login failed: " + e.getMessage());
            response.put("status", "error");
            return ResponseEntity.badRequest().body(response);
        }
    }

    @GetMapping("/test")
    public Map<String, String> test() {
        System.out.println("✅ AUTH TEST ENDPOINT HIT!");
        Map<String, String> response = new HashMap<>();
        response.put("message", "AuthController is working!");
        response.put("status", "success");
        return response;
    }
}