package com.zephyratech.controller;

import com.zephyratech.dto.LoginRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @PostMapping("/login")
    public Map<String, Object> login(@Valid @RequestBody LoginRequest request) {

        Map<String, Object> response = new HashMap<>();

        response.put("message", "Login Successful");
        response.put("email", request.getEmail());
        response.put("token", "dummy-jwt-token");

        return response;
    }

    @PostMapping("/guest")
    public Map<String, String> guestLogin() {

        Map<String, String> response = new HashMap<>();

        response.put("message", "Guest Access Granted");

        return response;
    }

    @PostMapping("/forgot-password")
    public Map<String, String> forgotPassword(
            @RequestParam String email) {

        Map<String, String> response = new HashMap<>();

        response.put("message",
                "Password reset link sent to " + email);

        return response;
    }
}