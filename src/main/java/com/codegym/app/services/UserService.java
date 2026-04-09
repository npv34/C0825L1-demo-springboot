package com.codegym.app.services;

import com.codegym.app.dto.CreateUserDTO;
import com.codegym.app.dto.ResponUserList;
import com.codegym.app.dto.UserDTO;
import com.codegym.app.entities.User;
import com.codegym.app.mappers.UserMapper;
import com.codegym.app.repositories.IUserRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements IUserService{
    private final IUserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(IUserRepository userRepository, 
                       UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public ResponUserList findAll(int page, int size) {
        // phan trang
        if (page > 0) {
            page = page - 1;
        }
        Pageable pageable = PageRequest.of(page, size);
        Page<User> list = userRepository.findAll(pageable);
        List<UserDTO> users = userMapper.toUserDTOs(list.getContent());
        ResponUserList reponUserList = new ResponUserList(users, page, size, list.getTotalPages(), list.getTotalElements());
        return reponUserList;
    }

    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }

    public UserDTO findById(Long id) {
        User user = userRepository.findById(id).get();
        return userMapper.toUserDTO(user);
    }

    public void create(CreateUserDTO userDTO) {
        User newUser = userMapper.toUser(userDTO);
        userRepository.save(newUser);
    }

    public ResponUserList findUserByKeyword(String keyword, int page, int size) {
        if (page > 0) {
            page = page - 1;
        }
        Pageable pageable = PageRequest.of(page, size);
        Page<User> list = userRepository.findByKeyword(keyword, pageable);
        List<UserDTO> users = userMapper.toUserDTOs(list.getContent());
        ResponUserList reponUserList = new ResponUserList(users, page, size, list.getTotalPages(), list.getTotalElements());
        return reponUserList;
    }
        
}
