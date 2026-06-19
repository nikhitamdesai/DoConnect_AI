package com.wipro.service;
 
import com.wipro.entity.User;
import com.wipro.dao.UserRepository;
import com.wipro.serviceimpl.UserServiceImpl;
 
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
 
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
 
public class UserServiceTest {
 
    @Mock
    private UserRepository repo;
 
    @InjectMocks
    private UserServiceImpl service;
 
    public UserServiceTest() {
        MockitoAnnotations.openMocks(this);
    }
 
    @Test
    void testRegisterUser() {
 
        User user = new User();
        user.setEmail("test@gmail.com");
 
        when(repo.save(any(User.class))).thenReturn(user);
 
        User saved = repo.save(user);
 
        assertEquals("test@gmail.com", saved.getEmail());
    }
}
 