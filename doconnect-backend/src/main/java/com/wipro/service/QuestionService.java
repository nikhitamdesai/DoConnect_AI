package com.wipro.service;
 
import java.util.List;
import com.wipro.dto.QuestionDTO;
 
public interface QuestionService {
 
    QuestionDTO addQuestion(QuestionDTO dto);
 
    List<QuestionDTO> getAllQuestions();
    QuestionDTO getQuestionById(Long Id);
    QuestionDTO updateQuestion(Long id, QuestionDTO dto);
    void deleteQuestion(Long id);
    List<QuestionDTO> getQuestionByTag(String tag);
    
}