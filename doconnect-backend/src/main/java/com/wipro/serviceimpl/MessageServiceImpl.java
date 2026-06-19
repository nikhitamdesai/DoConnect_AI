package com.wipro.serviceimpl;
 
import java.util.ArrayList;

import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.wipro.dao.MessageRepository;
import com.wipro.dto.MessageDTO;
import com.wipro.entity.Message;
import com.wipro.service.MessageService;
 
@Service
public class MessageServiceImpl implements MessageService {
 
    @Autowired
    private MessageRepository repo;
 
    @Override
    public MessageDTO sendMessage(MessageDTO dto) {
        Message msg = new Message();
        msg.setMessage(dto.getMessage());
 
        repo.save(msg);
        return dto;
    }
 
    @Override
    public List<MessageDTO> getMessagesByChatRoom(Long chatRoomId) {
        return new ArrayList<>();
    }
 
    @Override
    public void deleteMessage(Long id) {
        repo.deleteById(id);
    }
}