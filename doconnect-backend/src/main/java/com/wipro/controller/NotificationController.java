package com.wipro.controller;
 
import org.springframework.web.bind.annotation.*;
 
@RestController
@RequestMapping("/api/notifications")
@CrossOrigin("*")
 
public class NotificationController {
 
    @GetMapping("/test")
    public String notification() {
 
        return "Notification API Working";
    }
}