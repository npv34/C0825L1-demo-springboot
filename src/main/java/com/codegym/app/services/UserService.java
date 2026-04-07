package com.codegym.app.services;

import com.codegym.app.dto.UserDTO;
import com.codegym.app.entities.User;
import com.codegym.app.mappers.UserMapper;
import com.codegym.app.repositories.IUserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private final IUserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(IUserRepository userRepository, 
                       UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public List<UserDTO> findAll() {
        List<User> list = userRepository.findAll();
        List<UserDTO> userDTOs = new ArrayList<>();
        for (User user : list) {
            userDTOs.add(new UserDTO(user.id, user.email, user.firstName, user.lastName));
        }
       return userDTOs;
    }

    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }
}
