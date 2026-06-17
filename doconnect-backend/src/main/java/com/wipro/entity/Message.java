package com.wipro.entity;
 
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
 
@Entity
@Table(name="messages")
 
@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class Message {
 
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
 
    private Long id;
 
    private String message;
 
    private LocalDateTime timeStamp;
 
    @ManyToOne
    @JoinColumn(name="chatroom_id")
 
    private ChatRoom chatRoom;
}
 