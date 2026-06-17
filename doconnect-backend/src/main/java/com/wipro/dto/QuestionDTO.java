package com.wipro.dto;
 
import jakarta.validation.constraints.*;
import lombok.*;
 
@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class QuestionDTO {
 
    private Long id;
 
    @NotBlank(message="Title required")
    private String title;
 
    @NotBlank(message="Description required")
    private String description;
 
    private String tags;
}