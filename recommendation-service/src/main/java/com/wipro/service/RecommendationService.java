package com.wipro.service;

import java.util.List;
import com.wipro.dto.QuestionRecommendationDTO;

public interface RecommendationService {

    QuestionRecommendationDTO saveRecommendation(QuestionRecommendationDTO dto);

    List<QuestionRecommendationDTO> getRecommendationsByTag(String tag);

    List<QuestionRecommendationDTO> getAllRecommendations();
}