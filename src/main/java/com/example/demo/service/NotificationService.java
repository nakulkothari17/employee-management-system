package com.example.demo.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class NotificationService {

    @Async("taskExecutor")
    public CompletableFuture<String> sendEmail(String recipient)
            throws InterruptedException {
        System.out.println(" Sending email to: " + recipient+ " [Thread: " + Thread.currentThread().getName() + "]");
        Thread.sleep(3000);
        //!" Simulates calling external email API
        String result = "Email delivered to: " + recipient;
        System.out.println(" " + result);
        return CompletableFuture.completedFuture(result);
    }


    @Async("taskExecutor")
    public CompletableFuture<String> sendSMS(String phoneNumber)
            throws InterruptedException {
        System.out.println(" Sending SMS to: " + phoneNumber + "[Thread: " + Thread.currentThread().getName() + "]");
        Thread.sleep(2000);
        // !" Simulates calling SMS gateway
        String result = "SMS delivered to: " + phoneNumber;
        System.out.println(" " + result);
        return CompletableFuture.completedFuture(result);
    }
}
