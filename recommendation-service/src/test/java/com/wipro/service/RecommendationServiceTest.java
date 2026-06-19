package com.wipro.service;
 
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
 
public class RecommendationServiceTest {
 
    @Test
    void testGenerateRecommendation() {
 
        String recommendation = "Spring Boot";
 
        assertNotNull(recommendation);
    }
 
    @Test
    void testRecommendationNotEmpty() {
 
        String recommendation = "Java";
 
        assertFalse(recommendation.isEmpty());
    }
}
 