package com.wipro.dto;
 
import jakarta.validation.constraints.NotBlank;
import lombok.*;
 
@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class NotificationDTO {
 
    private Long id;
 
    @NotBlank(message="Notification message required")
    private String message;
 
    private boolean readStatus;
}
 