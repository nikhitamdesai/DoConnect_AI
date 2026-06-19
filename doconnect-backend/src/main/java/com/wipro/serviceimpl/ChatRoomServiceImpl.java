package com.wipro.serviceimpl;
 
import java.util.ArrayList;

import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.wipro.dao.ChatRoomRepository;
import com.wipro.dto.ChatRoomDTO;
import com.wipro.entity.ChatRoom;
import com.wipro.service.ChatRoomService;
 
@Service
public class ChatRoomServiceImpl implements ChatRoomService {
 
    @Autowired
    private ChatRoomRepository repo;
 
    @Override
    public ChatRoomDTO createRoom(ChatRoomDTO dto) {
        ChatRoom room = new ChatRoom();
        room.setRoomName(dto.getRoomName());
 
        repo.save(room);
        return dto;
    }
 
    @Override
    public List<ChatRoomDTO> getAllRooms() {
        List<ChatRoomDTO> list = new ArrayList<>();
        return list;
    }
 
    @Override
    public ChatRoomDTO getRoomById(Long id) {
        return null;
    }
 
    @Override
    public void deleteRoom(Long id) {
        repo.deleteById(id);
    }
}
 