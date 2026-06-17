package com.wipro.dao;
 
import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.entity.ChatRoom;
 
public interface ChatRoomRepository extends JpaRepository<ChatRoom,Long>{
 
}