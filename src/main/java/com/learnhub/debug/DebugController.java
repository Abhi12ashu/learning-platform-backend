package com.learnhub.debug;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/debug")
public class DebugController {
    
    public DebugController() {
        System.out.println("🐛 DEBUG CONTROLLER LOADED!");
    }

    @GetMapping("/test")
    public Map<String, String> test() {
        System.out.println("🐛 DEBUG TEST ENDPOINT HIT!");
        return Map.of(
            "message", "Debug controller is working!", 
            "status", "success"
        );
    }

    @PostMapping("/signup")
    public Map<String, String> signup(@RequestBody Map<String, String> userData) {
        System.out.println("🐛 DEBUG SIGNUP HIT: " + userData);
        return Map.of(
            "message", "Debug signup working!", 
            "status", "success",
            "username", userData.get("username")
        );
    }
}