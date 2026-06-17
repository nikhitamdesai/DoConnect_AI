package com.wipro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.wipro.dto.QuestionRecommendationDTO;
import com.wipro.service.RecommendationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/recommend")
@CrossOrigin("*")
public class RecommendationController {

    @Autowired
    private RecommendationService service;

    // ✅ CREATE
    @PostMapping
    public ResponseEntity<QuestionRecommendationDTO> saveRecommendation(
            @Valid @RequestBody QuestionRecommendationDTO dto) {

        return ResponseEntity.ok(service.saveRecommendation(dto));
    }

    // ✅ GET BY TAG
    @GetMapping("/{tag}")
    public ResponseEntity<List<QuestionRecommendationDTO>> getRecommendationsByTag(
            @PathVariable String tag) {

        return ResponseEntity.ok(service.getRecommendationsByTag(tag));
    }

    // ✅ GET ALL
    @GetMapping
    public ResponseEntity<List<QuestionRecommendationDTO>> getAllRecommendations() {

        return ResponseEntity.ok(service.getAllRecommendations());
    }
}