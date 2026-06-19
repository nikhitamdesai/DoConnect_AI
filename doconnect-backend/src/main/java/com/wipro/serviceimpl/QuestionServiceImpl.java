package com.wipro.serviceimpl;

import java.util.ArrayList;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.dao.QuestionRepository;
import com.wipro.dto.QuestionDTO;
import com.wipro.entity.Question;
import com.wipro.exception.ResourceNotFoundException;
import com.wipro.service.QuestionService;

@Service
public class QuestionServiceImpl implements QuestionService {

    @Autowired
    private QuestionRepository repo;

    // ✅ ADD QUESTION
    @Override
    public QuestionDTO addQuestion(QuestionDTO dto) {

        Question q = new Question();
        q.setTitle(dto.getTitle());
        q.setDescription(dto.getDescription());
        q.setTags(dto.getTags());

        repo.save(q);
        return dto;
    }

    // ✅ GET ALL
    @Override
    public List<QuestionDTO> getAllQuestions() {

        List<Question> list = repo.findAll();
        List<QuestionDTO> dtoList = new ArrayList<>();

        for (Question q : list) {

            QuestionDTO dto = new QuestionDTO();
            dto.setId(q.getId());
            dto.setTitle(q.getTitle());
            dto.setDescription(q.getDescription());
            dto.setTags(q.getTags());

            dtoList.add(dto);
        }

        return dtoList;
    }

    // ✅ GET BY ID
    @Override
    public QuestionDTO getQuestionById(Long id) {

        Question q = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found"));

        QuestionDTO dto = new QuestionDTO();
        dto.setId(q.getId());
        dto.setTitle(q.getTitle());
        dto.setDescription(q.getDescription());
        dto.setTags(q.getTags());

        return dto;
    }

    // ✅ UPDATE
    @Override
    public QuestionDTO updateQuestion(Long id, QuestionDTO dto) {

        Question q = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found"));

        q.setTitle(dto.getTitle());
        q.setDescription(dto.getDescription());
        q.setTags(dto.getTags());

        repo.save(q);
        return dto;
    }

    // ✅ DELETE
    @Override
    public void deleteQuestion(Long id) {
        repo.deleteById(id);
    }

    // ✅ GET BY TAG
    @Override
    public List<QuestionDTO> getQuestionByTag(String tag) {

        List<Question> questions = repo.findAll();
        List<QuestionDTO> dtoList = new ArrayList<>();

        for (Question q : questions) {

            if (q.getTags() != null && q.getTags().toString().contains(tag)) {

                QuestionDTO dto = new QuestionDTO();
                dto.setId(q.getId());
                dto.setTitle(q.getTitle());
                dto.setDescription(q.getDescription());
                dto.setTags(q.getTags());

                dtoList.add(dto);
            }
        }

        return dtoList;
    }
}
