package com.wipro.serviceimpl;
 
import java.util.ArrayList;

import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.wipro.dao.AnswerRepository;
import com.wipro.dto.AnswerDTO;
import com.wipro.entity.Answer;
import com.wipro.service.AnswerService;
 
@Service
public class AnswerServiceImpl implements AnswerService {
 
    @Autowired
    private AnswerRepository repo;
 
    @Override
    public AnswerDTO addAnswer(AnswerDTO dto) {
        Answer a = new Answer();
        a.setId(dto.getId());
        
        a.setContent(dto.getContent());
        a.setAiGenerated(dto.isAiGenerated());
 
        repo.save(a);
        return dto;
    }
 
    @Override
    public List<AnswerDTO> getAnswersByQuestion(Long questionId) {
        List<Answer> list = repo.findByQuestionId(questionId);
        List<AnswerDTO> dtoList = new ArrayList<>();
 
        for (Answer a : list) {
            dtoList.add(new AnswerDTO(
                    a.getId(),
                    a.getContent(),
                    a.isAiGenerated(),
                    questionId,
                    null));
        }
 
        return dtoList;
    }
 
    @Override
    public AnswerDTO updateAnswer(Long id, AnswerDTO dto) {
        return dto;
    }
 
    @Override
    public void deleteAnswer(Long id) {
        repo.deleteById(id);
    }
}
 
