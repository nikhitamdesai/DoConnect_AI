package com.wipro.serviceimpl;
 
import java.util.ArrayList;

import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.wipro.dao.NotificationRepository;
import com.wipro.dto.NotificationDTO;
import com.wipro.entity.Notification;
import com.wipro.service.NotificationService;
 
@Service
public class NotificationServiceImpl
        implements NotificationService {
 
    @Autowired
    private NotificationRepository repo;
 
    @Override
    public NotificationDTO createNotification(
            NotificationDTO dto) {
 
        Notification n = new Notification();
        n.setMessage(dto.getMessage());
        n.setReadStatus(false);
 
        repo.save(n);
        return dto;
    }
 
    @Override
    public List<NotificationDTO> getAllNotifications() {
        return new ArrayList<>();
    }
 
    @Override
    public NotificationDTO markAsRead(Long id) {
        return null;
    }
 
    @Override
    public void deleteNotification(Long id) {
        repo.deleteById(id);
    }
}
 