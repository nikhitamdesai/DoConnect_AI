package com.wipro.serviceimpl;
 
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
 
import com.wipro.dao.ModerationRepository;
import com.wipro.dto.ModerationDTO;
import com.wipro.entity.ModerationLog;
import com.wipro.service.ModerationService;
 
@Service
public class ModerationServiceImpl
        implements ModerationService {
 
    @Autowired
    private ModerationRepository repo;
 
    @Override
    public ModerationDTO checkContent(
            ModerationDTO dto) {
 
        String[] badWords = {
 
                "hate",
 
                "stupid",
 
                "abuse"
        };
 
        String status = "APPROVED";
 
        String flagged = "";
 
        for (String word : badWords) {
 
            if (dto.getContent()
                    .toLowerCase()
                    .contains(word)) {
 
                status = "BLOCKED";
 
                flagged = word;
 
                break;
            }
        }
 
        ModerationLog log =
                new ModerationLog();
 
        log.setContent(
                dto.getContent());
 
        log.setStatus(
                status);
 
        log.setFlaggedWord(
                flagged);
 
        repo.save(log);
 
        dto.setStatus(status);
 
        dto.setFlagged_word(flagged);
 
        return dto;
    }
}
 