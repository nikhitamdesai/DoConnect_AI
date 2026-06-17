package com.wipro.dao;
 
import org.springframework.data.jpa.repository.JpaRepository;
import com.wipro.entity.Notification;
 
public interface NotificationRepository extends JpaRepository<Notification,Long>{
 
}