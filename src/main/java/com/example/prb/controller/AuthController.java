package com.example.prb.controller;

import com.example.prb.config.JwtUtil;
import com.example.prb.model.User;
import com.example.prb.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/auth")
public class AuthController {
	

    @Autowired
    private UserRepository userRepository;

    // ✅ REGISTER
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        user.setPassword(encoder.encode(user.getPassword()));
        userRepository.save(user);
        return "User registered successfully";
    }

    // ✅ LOGIN (THIS MUST EXIST)
    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User existingUser = userRepository.findByEmail(user.getEmail());

        if (existingUser == null) {
            return "User not found";
        }

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        if (encoder.matches(user.getPassword(), existingUser.getPassword())) {
        	String token = JwtUtil.generateToken(existingUser.getEmail());
        	return token;
        } else {
            return "Invalid password";
        }
    }
    
    @GetMapping("/test")
    public String test() {
        return "Token working successfully!";
    }
}