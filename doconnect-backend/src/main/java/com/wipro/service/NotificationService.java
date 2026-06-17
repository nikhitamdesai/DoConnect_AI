package com.wipro.service;

import java.util.List;
import com.wipro.dto.NotificationDTO;

public interface NotificationService {
	NotificationDTO createNotification(NotificationDTO dto);
	List<NotificationDTO> getAllNotifications();
	NotificationDTO markAsRead(Long id);
	void deleteNotification(Long id);

}
