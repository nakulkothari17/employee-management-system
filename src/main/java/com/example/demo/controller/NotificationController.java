package com.example.demo.controller;

import com.example.demo.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @PostMapping("/email")
    public ResponseEntity<String> sendEmail(@RequestParam String recipient)
            throws Exception {
        CompletableFuture<String> future = notificationService.sendEmail(recipient);
        String result = future.get();
        // !" Wait and get the result
        return ResponseEntity.ok(result);
    }

    @PostMapping("/bulk-email")
    public ResponseEntity<Map<String, Object>> sendBulkEmail(@RequestBody List<String> recipients) throws Exception {
        long start = System.currentTimeMillis();
        //!" Launch all email tasks simultaneously
        List<CompletableFuture<String>> futures = new ArrayList<>();
        for (String recipient : recipients)
        {
            futures.add(notificationService.sendEmail(recipient));
        }
        //!" Wait for ALL to complete
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
       // !" Collect results
        List<String> results = new ArrayList<>();
        for (CompletableFuture<String> f : futures) results.add(f.get());
        long elapsed = System.currentTimeMillis() - start;
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("timeTaken", elapsed + "ms");
        response.put("results", results);
        return ResponseEntity.ok(response);
    }


    @PostMapping("/notify-all")
    public ResponseEntity<Map<String, String>> notifyAll(
            @RequestParam String email,
            @RequestParam String phone) throws Exception {
       // !" Both run in parallel — total time = max(3s, 2s) = 3s
        CompletableFuture<String> emailFuture = notificationService.sendEmail(email);
        CompletableFuture<String> smsFuture
                = notificationService.sendSMS(phone);
        CompletableFuture.allOf(emailFuture, smsFuture).join();
        Map<String, String> response = new HashMap<>();
        response.put("email", emailFuture.get());
        response.put("sms", smsFuture.get());
        return ResponseEntity.ok(response);
    }

}
