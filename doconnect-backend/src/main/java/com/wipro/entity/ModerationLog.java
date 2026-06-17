package com.wipro.entity;
 
import jakarta.persistence.*;


import lombok.*;
 
@Entity
@Table(name="moderation_logs")
 
@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class ModerationLog {
 
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
 
    private Long id;
 
    @Column(columnDefinition = "TEXT")
    private String content;
    
    @Column(name = "flagged_word")
    private String flaggedWord;
 
    private String status;
}
 