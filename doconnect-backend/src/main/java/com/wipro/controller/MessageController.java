package com.wipro.controller;
 
import org.springframework.web.bind.annotation.*;
 
@RestController
@RequestMapping("/api/messages")
@CrossOrigin("*")
 
public class MessageController {
 
    @GetMapping("/test")
    public String testMessage() {
 
        return "Message API Working";
    }
}