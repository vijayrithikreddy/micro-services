package com.ecommerce.authservice.service;

import com.ecommerce.authservice.dto.*;
import com.ecommerce.authservice.exception.InvalidCredentialsException;
import com.ecommerce.authservice.exception.UserAlreadyExistsException;
import com.ecommerce.authservice.exception.UserDoesntExistsException;
import com.ecommerce.authservice.feign.UserFeignClient;
import com.ecommerce.authservice.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{
    private final UserFeignClient userFeignClient;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;
    private final JwtUtil jwtUtil;
    @Override
    public AuthResponseDto login(LoginRequestDto loginRequestDto) {
        if (!userFeignClient.existsByEmail(loginRequestDto.getEmail()))
            throw new UserDoesntExistsException("User does not exists");

        UserAuthDto userAuthDto = userFeignClient.getUserForAuth(loginRequestDto.getEmail());

        if (!passwordEncoder.matches(
                loginRequestDto.getPassword(),
                userAuthDto.getPassword()))
            throw new InvalidCredentialsException("Invalid Email or password");

        String accesstoken = jwtUtil.generateAccessToken(userAuthDto);
        String refreshtoken  = jwtUtil.generateRefreshToken(userAuthDto);
        UserResponseDto userResponseDto = modelMapper.map(userAuthDto,UserResponseDto.class);


        return AuthResponseDto.builder().accessToken(accesstoken).refreshToken(refreshtoken).userResponseDto(userResponseDto).build();
    }

    @Override
    public UserResponseDto signup(UserRequestDto userRequestDto) {
        System.out.println("EMAIL = " + userRequestDto.getEmail());
        if (userFeignClient.existsByEmail(userRequestDto.getEmail()))
            throw new UserAlreadyExistsException("user already exists");

        userRequestDto.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
        return userFeignClient.registerUser(userRequestDto);


    }
}
