package com.factory.dashboard.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/health")
@CrossOrigin
public class HealthController {

    @GetMapping
    public String health() {
        return "OK";
    }
}
