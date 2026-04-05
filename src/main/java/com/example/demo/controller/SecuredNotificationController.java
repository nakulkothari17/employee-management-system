package com.example.demo.controller;

import com.example.demo.service.SecuredNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/secure")
public class SecuredNotificationController {

    @Autowired
    private SecuredNotificationService notificationService;

    @PostMapping("/email")
    public ResponseEntity<String> sendEmail(
            @RequestParam String recipient,
            Authentication auth) throws Exception {
        //!" Log who initiated the request
        System.out.println("Request by: " + auth.getName());
        CompletableFuture<String> future = notificationService.sendSecureEmail(recipient);
        return ResponseEntity.ok(future.get());
    }

    @PostMapping("/admin/broadcast")
    public ResponseEntity<String> broadcast(
            @RequestParam String message) throws Exception {
        CompletableFuture<String> future = notificationService.broadcastAll(message);
        return ResponseEntity.ok(future.get());
    }

    @GetMapping("/me")
    public ResponseEntity<Map<String, Object>> currentUser(Authentication auth) {
        Map<String, Object> info = new HashMap<>();
        info.put("username", auth.getName());
        info.put("roles", auth.getAuthorities());
        return ResponseEntity.ok(info);
    }
}
