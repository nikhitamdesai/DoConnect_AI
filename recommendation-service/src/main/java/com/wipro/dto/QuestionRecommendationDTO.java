package com.wipro.dto;

import jakarta.validation.constraints.NotBlank;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class QuestionRecommendationDTO {

	private Long id;

	@NotBlank(message = "Question text cannot be empty")

	private String questionText;

	private String tag;

	private String recommendedQuestion;

	private Double score;
}
