package com.ncu.event.authservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ncu.event.authservice.dto.AuthDto;
import com.ncu.event.authservice.dto.ReturnDto;
import com.ncu.event.authservice.dto.SignupDto;
import com.ncu.event.authservice.service.AuthService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    
    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup")
    public ResponseEntity<ReturnDto> signUp(@RequestBody SignupDto cred) {
        ReturnDto response = new ReturnDto();
        boolean isSuccess = authService.signUp(cred, response);
        
        if (isSuccess) {
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @PostMapping("/authenticate")
    public ResponseEntity<Map<String, String>> authenticate(@RequestBody AuthDto cred) {
        boolean isAuthenticated = authService.authenticate(cred);
        
        Map<String, String> response = new HashMap<>();
        
        if (isAuthenticated) {
            response.put("status", "success");
            response.put("message", "Authentication successful");
            response.put("email", cred.get_Email());
            return ResponseEntity.ok(response);
        }
        
        response.put("status", "failed");
        response.put("message", "Invalid email or password");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    @PostMapping("/validate")
    public ResponseEntity<Map<String, String>> validateUser(@RequestBody AuthDto cred) {
        boolean isValid = authService.authenticate(cred);
        
        Map<String, String> response = new HashMap<>();
        
        if (isValid) {
            response.put("status", "valid");
            response.put("message", "User credentials are valid");
            response.put("email", cred.get_Email());
            return ResponseEntity.ok(response);
        }
        
        response.put("status", "invalid");
        response.put("message", "Invalid credentials");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }
}