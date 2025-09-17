package com.example.demo.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class SchedulerService {
    @Scheduled(fixedRate = 2000)
    public void fixedRateScheduler() {
        System.out.println("გავიდა 2 წამი");
    }

    @Scheduled(fixedDelay = 3000)
    public void fixedDelayScheduler() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println("ამჟამინდელი დრო: " + now.format(formatter));
    }

    @Scheduled(cron = "0 * * * * ?")
    public void cronScheduler() {
        System.out.println("გავიდა 1 წუთი");
    }
}