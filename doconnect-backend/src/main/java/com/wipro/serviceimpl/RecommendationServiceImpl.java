package com.wipro.serviceimpl;

import java.util.ArrayList;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.dao.RecommendationRepository;
import com.wipro.dto.RecommendationDTO;
import com.wipro.entity.Recommendation;
import com.wipro.service.RecommendationService;

@Service
public class RecommendationServiceImpl implements RecommendationService {

    @Autowired
    private RecommendationRepository repo;

    // ✅ CREATE
    @Override
    public RecommendationDTO createRecommendation(RecommendationDTO dto) {

        Recommendation r = new Recommendation();
        r.setSuggestedQuestion(dto.getSuggestedQuestion());
        r.setTags(dto.getTags());

        repo.save(r);
        return dto;
    }

    // ✅ GET BY TAG
    @Override
    public List<RecommendationDTO> getRecommendationsByTag(String tag) {

        List<Recommendation> list = repo.findAll();
        List<RecommendationDTO> dtoList = new ArrayList<>();

        for (Recommendation r : list) {
            if (r.getTags() != null && r.getTags().toString().contains(tag)) {

                RecommendationDTO dto = new RecommendationDTO();
                dto.setId(r.getId());
                dto.setSuggestedQuestion(r.getSuggestedQuestion());
                dto.setTags(r.getTags());

                dtoList.add(dto);
            }
        }

        return dtoList;
    }

    // ✅ GET ALL
    @Override
    public List<RecommendationDTO> getAllRecommendations() {

        List<Recommendation> list = repo.findAll();
        List<RecommendationDTO> dtoList = new ArrayList<>();

        for (Recommendation r : list) {
            RecommendationDTO dto = new RecommendationDTO();
            dto.setId(r.getId());
            dto.setSuggestedQuestion(r.getSuggestedQuestion());
            dto.setTags(r.getTags());

            dtoList.add(dto);
        }

        return dtoList;
    }
}