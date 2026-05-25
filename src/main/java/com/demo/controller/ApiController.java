package com.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {

    @GetMapping("/ping")
    public ResponseEntity<?> ping() {
        return ResponseEntity.ok(Map.of("status", "ok"));
    }

    @GetMapping("/hydration")
    public ResponseEntity<?> getHydration() {
        return ResponseEntity.ok(Map.of("message", "hydration endpoint - implement logging and retrieval"));
    }

    @PostMapping("/hydration")
    public ResponseEntity<?> addHydration(@RequestBody Map<String, Object> payload) {
        return ResponseEntity.ok(Map.of("received", payload));
    }

    @GetMapping("/nutrition")
    public ResponseEntity<?> getNutrition() {
        return ResponseEntity.ok(Map.of("message", "nutrition endpoint - implement meal logging and summaries"));
    }

    @GetMapping("/ebooks")
    public ResponseEntity<?> getEbooks() {
        return ResponseEntity.ok(Map.of("message", "ebooks endpoint - implement upload and reading progress"));
    }
}
