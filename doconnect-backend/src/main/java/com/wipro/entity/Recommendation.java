package com.wipro.entity;
 
import jakarta.persistence.*;
import lombok.*;
 
@Entity
@Table(name="recommendations")
 
@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class Recommendation {
 
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
 
    private Long id;
 
    private String suggestedQuestion;
 
    private String tags;
}
 