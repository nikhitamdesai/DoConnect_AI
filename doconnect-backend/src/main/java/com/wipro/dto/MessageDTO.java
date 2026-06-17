package com.wipro.dto;
 
import jakarta.validation.constraints.NotBlank;
import lombok.*;
 
@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class MessageDTO {
 
    private Long id;
 
    @NotBlank(message="Message cannot be empty")
    private String message;
 
    private Long chatRoomId;
}
 