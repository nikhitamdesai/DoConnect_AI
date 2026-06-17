package com.wipro.entity;
 
import java.time.LocalDateTime;
import java.util.List;
import jakarta.persistence.*;
import lombok.*;
 
@Entity
@Table(name="questions")
 
@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class Question {
 
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
 
    private Long id;
 
    private String title;
 
    private String description;
 
    private String tags;
 
    private LocalDateTime createdAt;
 
    @ManyToOne
    @JoinColumn(name="user_id")
 
    private User user;
 
   
}
 