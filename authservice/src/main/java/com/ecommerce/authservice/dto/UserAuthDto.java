package com.ecommerce.authservice.dto;

import com.ecommerce.authservice.enums.Role;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserAuthDto {

    private Integer id;
    private String name;
    private String email;
    private String password;
    private Role role;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}