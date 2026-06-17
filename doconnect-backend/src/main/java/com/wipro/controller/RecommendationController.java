package com.wipro.controller;
 
import org.springframework.web.bind.annotation.*;
 
@RestController
@RequestMapping("/api/recommendations")
@CrossOrigin("*")
 
public class RecommendationController {
 
    @GetMapping("/suggest")
    public String recommend() {
 
        return "Recommendation API Working";
    }
}
 