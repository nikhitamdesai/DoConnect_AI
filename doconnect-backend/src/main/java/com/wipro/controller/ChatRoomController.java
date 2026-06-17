package com.wipro.controller;
 
import org.springframework.beans.factory.annotation.Autowired;
 
import org.springframework.messaging.handler.annotation.MessageMapping;
 
import org.springframework.messaging.handler.annotation.SendTo;
 
import org.springframework.stereotype.Controller;
 
import com.wipro.dao.ChatRoomRepository;
import com.wipro.dto.ChatRoomDTO;
import com.wipro.entity.ChatRoom;
 
@Controller
 
public class ChatRoomController {
 
    @Autowired
    private ChatRoomRepository repo;
 
    @MessageMapping("/chat/send")
 
    @SendTo("/topic/messages")
 
    public ChatRoomDTO
 
    sendMessage(
 
            ChatRoomDTO dto) {
 
        ChatRoom msg =
                new ChatRoom();
 
        msg.setSender(
                dto.getSender());
 
        msg.setMessage(
                dto.getMessage());
 
        repo.save(msg);
 
        return dto;
    }
}
 