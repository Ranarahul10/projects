package com.project.learningtogether.service;

import com.project.learningtogether.entity.User;
import com.project.learningtogether.repository.UserRepository;
import com.project.learningtogether.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil){
        this.userRepository = userRepository; this.passwordEncoder = passwordEncoder; this.jwtUtil = jwtUtil;
    }
    public User signup(String name, String email, String rawPassword, String role){
        if(userRepository.existsByEmail(email)) throw new RuntimeException("Email exists");
        User u = new User(); u.setName(name); u.setEmail(email); u.setPassword(passwordEncoder.encode(rawPassword)); u.setRole(role==null?"STUDENT":role);
        return userRepository.save(u);
    }
    public String login(String email, String rawPassword){
        User u = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Invalid creds"));
        if(!passwordEncoder.matches(rawPassword, u.getPassword())) throw new RuntimeException("Invalid creds");
        return jwtUtil.generateToken(u.getId(), u.getEmail(), u.getRole());
    }
}
