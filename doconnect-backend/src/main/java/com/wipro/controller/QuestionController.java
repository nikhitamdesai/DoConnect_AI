package com.wipro.controller;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import com.wipro.dto.QuestionDTO;
import com.wipro.service.QuestionService;
 
import jakarta.validation.Valid;
 
@RestController
@RequestMapping("/api/questions")
@CrossOrigin("*")
 
public class QuestionController {
 
    @Autowired
    private QuestionService questionService;
 
    @PostMapping("/add")
    public ResponseEntity<QuestionDTO> addQuestion(
            @Valid @RequestBody QuestionDTO dto) {
 
        return ResponseEntity.ok(
                questionService.addQuestion(dto));
    }
 
    @GetMapping("/all")
    public ResponseEntity<List<QuestionDTO>> getAllQuestions() {
 
        return ResponseEntity.ok(
                questionService.getAllQuestions());
    }
}
 