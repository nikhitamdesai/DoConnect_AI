package com.wipro.controller;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import com.wipro.dto.AnswerDTO;
import com.wipro.service.AnswerService;
 
import jakarta.validation.Valid;
 
@RestController
@RequestMapping("/api/answers")
@CrossOrigin("*")
 
public class AnswerController {
 
    @Autowired
    private AnswerService answerService;
 
    @PostMapping("/add")
    public ResponseEntity<AnswerDTO> addAnswer(
            @Valid @RequestBody AnswerDTO dto) {
 
        return ResponseEntity.ok(
                answerService.addAnswer(dto));
    }
}