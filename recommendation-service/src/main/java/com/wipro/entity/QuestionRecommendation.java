package com.wipro.entity;
 
import jakarta.persistence.*;
 
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
 
@Entity
 
@Table(name = "question_recommendations")
 
@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class QuestionRecommendation {
 
    @Id
 
    @GeneratedValue(
            strategy = GenerationType.IDENTITY)
 
    private Long id;
 
    @Column(name = "question_text")
 
    private String questionText;
 
    private String tag;
 
    @Column(name = "recommended_question")
 
    private String recommendedQuestion;
 
    private Double score;
}
 