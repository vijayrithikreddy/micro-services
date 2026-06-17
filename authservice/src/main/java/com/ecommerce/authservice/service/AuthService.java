package com.ecommerce.authservice.service;

import com.ecommerce.authservice.dto.AuthResponseDto;
import com.ecommerce.authservice.dto.LoginRequestDto;
import com.ecommerce.authservice.dto.UserRequestDto;
import com.ecommerce.authservice.dto.UserResponseDto;

public interface AuthService {
    AuthResponseDto login(LoginRequestDto loginRequestDto);
    UserResponseDto signup(UserRequestDto userRequestDto);
}
