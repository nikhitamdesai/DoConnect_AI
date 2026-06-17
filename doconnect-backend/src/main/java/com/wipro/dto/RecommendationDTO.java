package com.wipro.dto;
 
import jakarta.validation.constraints.NotBlank;
import lombok.*;
 
@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class RecommendationDTO {
 
    private Long id;
 
    @NotBlank(message="Suggested question required")
    private String suggestedQuestion;
 
    private String tags;
}