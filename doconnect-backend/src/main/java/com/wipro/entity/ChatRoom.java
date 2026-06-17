package com.wipro.entity;
 
import java.util.List;

import jakarta.persistence.*;
import lombok.*;
 
@Entity
@Table(name="chat_rooms")
 
@Data
@NoArgsConstructor
@AllArgsConstructor
 
public class ChatRoom {
	
	private String sender;
	private String message;

	public String getSender() {
	    return sender;
	}

	public void setSender(String sender) {
	    this.sender = sender;
	}

	public String getMessage() {
	    return message;
	}

	public void setMessage(String message) {
	    this.message = message;
	}
 
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
 
    private Long id;
 
    private String roomName;
    
    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;
 
    @OneToMany(mappedBy="chatRoom",
            cascade=CascadeType.ALL)
 
    private List<Message> messages;
}
 