package com.wipro.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wipro.entity.QuestionRecommendation;

public interface RecommendationRepository

		extends JpaRepository<QuestionRecommendation, Long> {

	List<QuestionRecommendation>

			findByTag(String tag);
}