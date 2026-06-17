package com.wipro.dto;
 
import jakarta.validation.constraints.NotBlank;
import lombok.*;
 
@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class ModerationDTO {


    private String content;
 
    private String flagged_word;
    
    private String status;
}
 