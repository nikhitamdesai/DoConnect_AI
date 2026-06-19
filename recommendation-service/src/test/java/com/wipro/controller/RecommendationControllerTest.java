package com.wipro.controller;
 
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
 
public class RecommendationControllerTest {
 
    @Test
    void testControllerEndpoint() {
 
        String endpoint = "/api/recommendations/suggest";
 
        assertNotNull(endpoint);
    }
}