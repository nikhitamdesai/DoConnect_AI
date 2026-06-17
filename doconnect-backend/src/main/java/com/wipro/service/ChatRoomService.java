package com.wipro.service;

import java.util.List;
import com.wipro.dto.ChatRoomDTO;
public interface ChatRoomService {
	ChatRoomDTO createRoom(ChatRoomDTO dto);
	List<ChatRoomDTO> getAllRooms();
	ChatRoomDTO getRoomById(Long id);
	void deleteRoom(Long id);

}
