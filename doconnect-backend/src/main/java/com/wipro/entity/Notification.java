package com.wipro.entity;
 
import jakarta.persistence.*;
import lombok.*;
 
@Entity
@Table(name="notifications")
 
@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class Notification {
 
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
 
    private Long id;
 
    private String message;
 
    private boolean readStatus;
}
 