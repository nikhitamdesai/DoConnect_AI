package com.wipro.service;
 
import java.util.List;
import com.wipro.dto.UserDTO;
 
public interface UserService {
 
    UserDTO register(UserDTO dto);
    UserDTO login(String email, String password);
 
    List<UserDTO> getAllUsers();
    UserDTO getUserById(Long id);
    UserDTO updateUser(Long id, UserDTO dto);
    void deleteUser(Long id);
}