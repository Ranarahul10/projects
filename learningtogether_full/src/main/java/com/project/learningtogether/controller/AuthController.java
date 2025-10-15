package com.project.learningtogether.controller;

import com.project.learningtogether.entity.User;
import com.project.learningtogether.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService){ this.authService = authService; }
    @PostMapping("/signup") public ResponseEntity<?> signup(@RequestBody Map<String,String> body){
        User u = authService.signup(body.get("name"), body.get("email"), body.get("password"), body.get("role"));
        return ResponseEntity.ok(Map.of("id", u.getId(), "email", u.getEmail()));
    }
    @PostMapping("/login") public ResponseEntity<?> login(@RequestBody Map<String,String> body){
        String token = authService.login(body.get("email"), body.get("password")); return ResponseEntity.ok(Map.of("token", token));
    }
}
