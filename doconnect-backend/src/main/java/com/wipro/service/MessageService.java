package com.wipro.service;

import java.util.List;
import com.wipro.dto.MessageDTO;

public interface MessageService {
	MessageDTO sendMessage(MessageDTO dto);
	List<MessageDTO> getMessagesByChatRoom(Long chatRoomId);
	void deleteMessage(Long id);

}
