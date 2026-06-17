package com.wipro.controller;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import com.wipro.dto.AnalyticsDTO;
import com.wipro.service.AnalyticsService;
 
@RestController
 
@RequestMapping("/api/analytics")
 
@CrossOrigin("*")
 
public class AnalyticsController {
 
    @Autowired
    private AnalyticsService service;
 
    @GetMapping("/summary")
 
    public ResponseEntity<AnalyticsDTO>
 
    getAnalytics() {
 
        return ResponseEntity.ok(
 
                service.getAnalytics()
        );
    }
}
 