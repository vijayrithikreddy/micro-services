package com.ecommerce.userservice.service;

import com.ecommerce.userservice.dto.UserRequestDto;
import com.ecommerce.userservice.dto.UserResponseDto;
import com.ecommerce.userservice.entity.User;

import java.util.List;

public interface UserService {

    // Controller/API methods
    UserResponseDto registerUser(UserRequestDto userRequestDto);

    UserResponseDto getUserById(Integer id);

    UserResponseDto getUserByEmail(String email);

    List<UserResponseDto> getAllUsers();

    UserResponseDto updateUser(Integer id, UserRequestDto userRequestDto);

    void deleteUser(Integer id);

    // Internal methods
    User findById(Integer id);

    User findByEmail(String email);

    boolean existsByEmail(String email);

    User save(User user);
}