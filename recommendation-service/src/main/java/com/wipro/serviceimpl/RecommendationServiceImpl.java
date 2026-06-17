package com.wipro.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.dao.RecommendationRepository;
import com.wipro.dto.QuestionRecommendationDTO;
import com.wipro.entity.QuestionRecommendation;
import com.wipro.service.RecommendationService;

@Service
public class RecommendationServiceImpl implements RecommendationService {

    @Autowired
    private RecommendationRepository repo;

    // ✅ SAVE
    @Override
    public QuestionRecommendationDTO saveRecommendation(QuestionRecommendationDTO dto) {

        QuestionRecommendation entity = new QuestionRecommendation();

        entity.setQuestionText(dto.getQuestionText());
        entity.setTag(dto.getTag());
        entity.setRecommendedQuestion(dto.getRecommendedQuestion());
        entity.setScore(dto.getScore());

        repo.save(entity);

        return dto;
    }

    // ✅ GET BY TAG
    @Override
    public List<QuestionRecommendationDTO> getRecommendationsByTag(String tag) {

        List<QuestionRecommendation> list = repo.findByTag(tag);
        List<QuestionRecommendationDTO> dtoList = new ArrayList<>();

        for (QuestionRecommendation r : list) {
            dtoList.add(new QuestionRecommendationDTO(
                    r.getId(),
                    r.getQuestionText(),
                    r.getTag(),
                    r.getRecommendedQuestion(),
                    r.getScore()
            ));
        }

        return dtoList;
    }

    // ✅ GET ALL
    @Override
    public List<QuestionRecommendationDTO> getAllRecommendations() {

        List<QuestionRecommendation> list = repo.findAll();
        List<QuestionRecommendationDTO> dtoList = new ArrayList<>();

        for (QuestionRecommendation r : list) {
            dtoList.add(new QuestionRecommendationDTO(
                    r.getId(),
                    r.getQuestionText(),
                    r.getTag(),
                    r.getRecommendedQuestion(),
                    r.getScore()
            ));
        }

        return dtoList;
    }
}