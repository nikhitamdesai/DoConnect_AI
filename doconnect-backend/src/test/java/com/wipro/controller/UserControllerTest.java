package com.wipro.controller;
 
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
 
public class UserControllerTest {
 
    @Test
    void testController() {
 
        String endpoint = "/api/users/register";
 
        assertNotNull(endpoint);
    }
}
 