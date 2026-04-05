package com.example.demo.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class SecuredNotificationService {

    @Async("taskExecutor")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public CompletableFuture<String> sendSecureEmail(String recipient)
            throws InterruptedException {
        Authentication auth = SecurityContextHolder
                .getContext().getAuthentication();
        String sender = (auth != null) ? auth.getName() : "unknown";
        System.out.println(" Sending email to: " + recipient
                + " | Triggered by: " + sender
                + " | Thread: " + Thread.currentThread().getName());
        Thread.sleep(2000); //!" Simulate email API
        return CompletableFuture.completedFuture(
                "Email to " + recipient + " sent by [" + sender + "]"
        );
    }

    @Async("taskExecutor")
    @PreAuthorize("hasRole('ADMIN')")
    public CompletableFuture<String> broadcastAll(String message)
            throws InterruptedException {
        Authentication auth = SecurityContextHolder
                .getContext().getAuthentication();
        String admin = auth.getName();
        System.out.println(" Broadcast by admin [" + admin + "]"
                        + " | Thread: " + Thread.currentThread().getName());
        Thread.sleep(1500);
        return CompletableFuture.completedFuture(
                "Broadcast sent by admin [" + admin + "]"
        );
    }
}
