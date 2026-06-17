package com.wipro.entity;
 
import java.util.List;
import jakarta.persistence.*;
import lombok.*;
 
@Entity
@Table(name="users")
 
@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class User {
 
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
 
    private String name;
 
    @Column(unique=true)
    private String email;
 
    private String password;
 
    private String role;
 
    @OneToMany(mappedBy="user",
            cascade=CascadeType.ALL)
 
    private List<Question> questions;
 
    @OneToMany(mappedBy="user",
            cascade=CascadeType.ALL)
 
    private List<Answer> answers;
    
    @OneToMany(
    		mappedBy="user",
    		cascade=CascadeType.ALL)
    		 
    		private List<ChatRoom> chatRooms;
}
 