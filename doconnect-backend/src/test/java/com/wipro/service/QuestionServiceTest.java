package com.wipro.service;
 
import com.wipro.entity.Question;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
 
public class QuestionServiceTest {
 
    @Test
    void testAddQuestion() {
 
        Question q = new Question();
        q.setTitle("Java");
 
        assertEquals("Java", q.getTitle());
    }
}