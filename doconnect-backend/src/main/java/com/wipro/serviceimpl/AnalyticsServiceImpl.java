package com.wipro.serviceimpl;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
 
import com.wipro.dao.UserRepository;
import com.wipro.dao.QuestionRepository;
import com.wipro.dao.ModerationRepository;
// import com.wipro.dao.ChatRoomRepository;
 
import com.wipro.dto.AnalyticsDTO;
import com.wipro.service.AnalyticsService;
 
@Service
public class AnalyticsServiceImpl
        implements AnalyticsService {
 
    @Autowired
    private UserRepository userRepo;
 
    @Autowired
    private QuestionRepository questionRepo;
 
    @Autowired
    private ModerationRepository moderationRepo;
 
    // Uncomment later after chat module
 
    // @Autowired
    // private ChatMessageRepository chatRepo;
 
    @Override
    public AnalyticsDTO getAnalytics() {
 
        long users =
                userRepo.count();
 
        long questions =
                questionRepo.count();
 
        long blocked =
                moderationRepo.count();
 
        long messages = 0;
 
        // later:
        // long messages = chatRepo.count();
 
        return new AnalyticsDTO(
 
                users,
 
                questions,
 
                messages,
 
                blocked
        );
    }
}
 