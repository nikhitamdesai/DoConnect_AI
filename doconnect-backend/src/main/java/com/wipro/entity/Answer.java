package com.wipro.entity;
 
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
 
@Entity
@Table(name="answers")
 
@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class Answer {
 
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
 
    private Long id;
 
    private String content;
 
    private boolean aiGenerated;
 
    private LocalDateTime createdAt;
 
    @ManyToOne
    @JoinColumn(name="question_id")
 
    private Question question;
 
    @ManyToOne
    @JoinColumn(name="user_id")
 
    private User user;
}
 