package com.wipro.controller;
 
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import com.wipro.dto.UserDTO;
import com.wipro.service.UserService;
 
import jakarta.validation.Valid;
 
@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
 
public class UserController {
 
    @Autowired
    private UserService userService;
 
    @PostMapping("/register")
    public ResponseEntity<UserDTO> registerUser(
            @Valid @RequestBody UserDTO dto) {
 
        return ResponseEntity.ok(
                userService.register(dto));
    }
 
    @GetMapping("/all")
    public ResponseEntity<List<UserDTO>> getAllUsers() {
 
        return ResponseEntity.ok(
                userService.getAllUsers());
    }
}
 