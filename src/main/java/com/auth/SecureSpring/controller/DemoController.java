package com.auth.SecureSpring.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/demo")
public class DemoController {

    @GetMapping("/hello-user")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')") // Only USER or ADMIN can access
    public ResponseEntity<String> sayHelloUser() {
        return ResponseEntity.ok("Hello from a secured endpoint for Users!");
    }

    @GetMapping("/hello-admin")
    @PreAuthorize("hasRole('ADMIN')") // Only ADMIN can access
    public ResponseEntity<String> sayHelloAdmin() {
        return ResponseEntity.ok("Hello from a secured endpoint for Admins!");
    }
}