package com.wipro.service;
 
import com.wipro.entity.Answer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
 
public class AnswerServiceTest {
 
    @Test
    void testAddAnswer() {
 
        Answer answer = new Answer();
        answer.setContent("Java answer");
 
        assertEquals("Java answer", answer.getContent());
    }
}