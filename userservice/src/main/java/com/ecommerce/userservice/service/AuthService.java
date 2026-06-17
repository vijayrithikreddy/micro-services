package com.ecommerce.userservice.service;

import com.ecommerce.userservice.dto.AuthResponseDto;
import com.ecommerce.userservice.dto.LoginRequestDto;
import com.ecommerce.userservice.dto.UserRequestDto;
import com.ecommerce.userservice.dto.UserResponseDto;

public interface AuthService {

    UserResponseDto signup(UserRequestDto request);

    AuthResponseDto login(LoginRequestDto request);
}