package com.example.Assignment_CrudAuth.controller;

import com.example.Assignment_CrudAuth.dto.*;
import com.example.Assignment_CrudAuth.enums.Role;
import com.example.Assignment_CrudAuth.entity.User;
import com.example.Assignment_CrudAuth.repository.UserRepository;
import com.example.Assignment_CrudAuth.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest req){

        User user = new User();
        user.setUsername(req.username());
        user.setPassword(encoder.encode(req.password()));

        // set role from request
        user.setRole(Role.valueOf(req.role().toUpperCase()));

        userRepo.save(user);

        return "Registered Successfully";
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest req){

        User user = userRepo.findByUsername(req.username())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if(!encoder.matches(req.password(), user.getPassword()))
            throw new RuntimeException("Invalid password");

        String token = jwtService.generate(user.getUsername(), user.getRole().name());

        return new AuthResponse(token);
    }
}