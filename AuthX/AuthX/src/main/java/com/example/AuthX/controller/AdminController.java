package com.example.AuthX.controller;

import com.example.AuthX.dto.MessageResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
@Tag(name = "Admin", description = "Admin-only endpoints (role-based authorization demo)")
public class AdminController {

    @GetMapping("/dashboard")
    @Operation(summary = "Admin-only endpoint")
    public ResponseEntity<MessageResponse> dashboard() {
        return ResponseEntity.ok(new MessageResponse("Welcome, Admin! This is a protected route."));
    }
}