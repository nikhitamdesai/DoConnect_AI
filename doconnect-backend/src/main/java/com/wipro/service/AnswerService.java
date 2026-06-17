package com.wipro.service;
import java.util.List;
import com.wipro.dto.AnswerDTO;

public interface AnswerService {
	AnswerDTO addAnswer(AnswerDTO dto);
	List<AnswerDTO> getAnswersByQuestion(Long questionId);
	AnswerDTO updateAnswer(Long id,AnswerDTO dto);
	void deleteAnswer(Long id);

}
