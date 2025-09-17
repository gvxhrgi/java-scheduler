package com.example.demo.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class SecondService {

    @Autowired
    private FirstService firstService;

    public void callFirstService() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

        System.out.println("მეთოდის გამოძახება დაიწყო: " + LocalDateTime.now().format(formatter));

        firstService.longRunningTask();

        System.out.println("მეთოდის გამოძახება დასრულდა: " + LocalDateTime.now().format(formatter));
        System.out.println("მეორე სერვისი არ ელოდება პირველის დასრულებას!");
    }
}
