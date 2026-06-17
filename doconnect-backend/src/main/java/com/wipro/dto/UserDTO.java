package com.wipro.dto;
 
import jakarta.validation.constraints.*;
import lombok.*;
 
@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class UserDTO {
 
    private Long id;
 
    @NotBlank(message="Name required")
    private String name;
 
    @Email(message="Invalid email")
    private String email;
 
    @Size(min=6,
          message="Password minimum 6 chars")
 
    private String password;
    private String role;
}
 