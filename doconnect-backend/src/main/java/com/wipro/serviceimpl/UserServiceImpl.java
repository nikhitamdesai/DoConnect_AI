package com.wipro.serviceimpl;

import java.util.ArrayList;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.wipro.dao.UserRepository;
import com.wipro.dto.UserDTO;
import com.wipro.entity.User;
import com.wipro.exception.ResourceNotFoundException;
import com.wipro.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ✅ REGISTER
    @Override
    public UserDTO register(UserDTO dto) {

        logger.info("Register request started");

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(dto.getRole());

        repo.save(user);

        logger.info("User created successfully");

        return dto;
    }

    // ✅ LOGIN
    @Override
    public UserDTO login(String email, String password) {

        User user = repo.findByEmail(email);
        
        if (user == null || !passwordEncoder.matches(password, user.getPassword())) {
            throw new ResourceNotFoundException("Invalid credentials");
        }

        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPassword(user.getPassword());
        dto.setRole(user.getRole());

        return dto;
    }

    // ✅ GET ALL USERS
    @Override
    public List<UserDTO> getAllUsers() {

        List<User> users = repo.findAll();
        List<UserDTO> dtoList = new ArrayList<>();

        for (User u : users) {
            UserDTO dto = new UserDTO();
            dto.setId(u.getId());
            dto.setName(u.getName());
            dto.setEmail(u.getEmail());
            dto.setPassword(u.getPassword());
            dto.setRole(u.getRole());

            dtoList.add(dto);
        }

        return dtoList;
    }

    // ✅ GET USER BY ID
    @Override
    public UserDTO getUserById(Long id) {

        User user = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPassword(user.getPassword());
        dto.setRole(user.getRole());

        return dto;
    }

    // ✅ UPDATE USER
    @Override
    public UserDTO updateUser(Long id, UserDTO dto) {

        User user = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        repo.save(user);

        return dto;
    }

    // ✅ DELETE USER
    @Override
    public void deleteUser(Long id) {
        repo.deleteById(id);
    }
}
