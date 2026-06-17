package com.wipro.dao;
 
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.wipro.entity.Message;
 
public interface MessageRepository extends JpaRepository<Message,Long>{
 
    List<Message> findByChatRoomId(Long chatRoomId);
}