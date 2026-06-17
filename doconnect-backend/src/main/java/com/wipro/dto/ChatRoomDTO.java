package com.wipro.dto;
 
import jakarta.validation.constraints.NotBlank;
import lombok.*;
 
@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class ChatRoomDTO {
 
    private Long id;
    private String sender;
    private String message;
 
    @NotBlank(message="Room name required")
    private String roomName;
    
   
}