package com.ecommerce.authservice.controller;

import com.ecommerce.authservice.dto.AuthResponseDto;
import com.ecommerce.authservice.dto.LoginRequestDto;
import com.ecommerce.authservice.dto.UserRequestDto;
import com.ecommerce.authservice.dto.UserResponseDto;
import com.ecommerce.authservice.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@RequestBody LoginRequestDto loginRequestDto){
        return ResponseEntity.ok(authService.login(loginRequestDto));
    }
    @PostMapping("/signup")
    public ResponseEntity<UserResponseDto> signup(@RequestBody UserRequestDto userRequestDto){
        return ResponseEntity.ok(authService.signup(userRequestDto));
    }
}
