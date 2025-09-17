package com.example.demo.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.util.concurrent.CompletableFuture;

@Service
public class FirstService {

    @Async
    public CompletableFuture<Void> longRunningTask() {
        System.out.println("პირველი სერვისი დაიწყო: " + Thread.currentThread().getName());

        long number = 0;

        for (int i = 0; i < 1_000_000; i++) {
            number += 1;
        }

        System.out.println("Loop-ის შედეგი: " + number);
        System.out.println("პირველი სერვისი დასრულდა: " + Thread.currentThread().getName());

        return CompletableFuture.completedFuture(null);
    }
}