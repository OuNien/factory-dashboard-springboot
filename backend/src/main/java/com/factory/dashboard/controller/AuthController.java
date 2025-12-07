package com.factory.dashboard.controller;

import com.factory.dashboard.dto.LoginRequest;
import com.factory.dashboard.dto.LoginResponse;
import com.factory.dashboard.entity.User;
import com.factory.dashboard.repository.UserRepository;
import com.factory.dashboard.security.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final UserRepository users;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AuthController(AuthenticationManager authManager, JwtService jwtService, UserRepository users) {
        this.authManager = authManager;
        this.jwtService = jwtService;
        this.users = users;

        if (users.count() == 0) {
            User admin = new User("admin", encoder.encode("admin"), "ADMIN");
            users.save(admin);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest req) {
        var token = new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword());
        authManager.authenticate(token);

        var user = users.findByUsername(req.getUsername()).orElseThrow();
        String jwt = jwtService.generateToken(user.getUsername(), Map.of("role", user.getRole()));
        return ResponseEntity.ok(new LoginResponse(jwt, user.getRole()));
    }
}
