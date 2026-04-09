package com.codegym.app.services;

import com.codegym.app.dto.CreateUserDTO;
import com.codegym.app.dto.ResponUserList;
import com.codegym.app.dto.UserDTO;

public interface IUserService {
    ResponUserList findAll(int page, int size);
    UserDTO findById(Long id);
    void create(CreateUserDTO userDTO);
    void deleteById(Long id);
    ResponUserList findUserByKeyword(String keyword, int page, int size);
}
