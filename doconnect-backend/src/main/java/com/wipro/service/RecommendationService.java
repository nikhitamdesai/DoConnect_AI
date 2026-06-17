package com.wipro.service;

import java.util.List;
import com.wipro.dto.RecommendationDTO;

public interface RecommendationService {

    RecommendationDTO createRecommendation(RecommendationDTO dto);

    List<RecommendationDTO> getRecommendationsByTag(String tag);

    List<RecommendationDTO> getAllRecommendations();
}
