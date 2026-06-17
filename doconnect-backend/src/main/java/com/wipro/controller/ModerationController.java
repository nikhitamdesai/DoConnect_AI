package com.wipro.controller;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import com.wipro.dto.ModerationDTO;
import com.wipro.service.ModerationService;
 
@RestController
 
@RequestMapping("/api/moderation")
 
@CrossOrigin("*")
 
public class ModerationController {
 
    @Autowired
    private ModerationService service;
 
    @PostMapping("/check")
 
    public ResponseEntity<ModerationDTO>
 
    checkContent(
 
            @RequestBody
            ModerationDTO dto) {
 
        return ResponseEntity.ok(
 
                service.checkContent(dto));
    }
}
 