package com.wipro.dto;
 
import jakarta.validation.constraints.NotBlank;
import lombok.*;
 
@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class AnswerDTO {
 
    private Long id;
 
    @NotBlank(message="Answer content required")
    private String content;
 
    private boolean aiGenerated;
 
    private Long questionId;
 
    private Long userId;
}
 