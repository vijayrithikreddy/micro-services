package com.ecommerce.userservice.service.impl;

import com.ecommerce.userservice.dto.AuthResponseDto;
import com.ecommerce.userservice.dto.LoginRequestDto;

import com.ecommerce.userservice.dto.UserRequestDto;
import com.ecommerce.userservice.dto.UserResponseDto;
import com.ecommerce.userservice.entity.User;
import com.ecommerce.userservice.exception.InvalidCredentialsException;
import com.ecommerce.userservice.exception.UserAlreadyExistsException;

import com.ecommerce.userservice.service.AuthService;
import com.ecommerce.userservice.service.UserService;
import com.ecommerce.userservice.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final JwtUtil jwtUtil;
    private final UserService userService;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponseDto signup(UserRequestDto signupRequestDto) {

        if (userService.existsByEmail(signupRequestDto.getEmail())) {
            throw new UserAlreadyExistsException(
                    "User already exists with email: " + signupRequestDto.getEmail()
            );
        }

        signupRequestDto.setPassword(
                passwordEncoder.encode(signupRequestDto.getPassword())
        );

        return userService.registerUser(signupRequestDto);
    }

    @Override
    public AuthResponseDto login(LoginRequestDto loginRequestDto) {

        User user = userService.findByEmail(loginRequestDto.getEmail());

        boolean isValidPassword = passwordEncoder.matches(
                loginRequestDto.getPassword(),
                user.getPassword()
        );

        if (!isValidPassword) {
            throw new InvalidCredentialsException(
                    "Invalid email or password"
            );
        }
        String accessToken = jwtUtil.generateAccessToken(user);
        String refreshToken = jwtUtil.generateRefreshToken(user);



        return AuthResponseDto.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .userResponseDto(modelMapper.map(user,UserResponseDto.class))
                .build();
    }
}