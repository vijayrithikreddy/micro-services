package com.ecommerce.authservice.feign;

import com.ecommerce.authservice.dto.UserAuthDto;
import com.ecommerce.authservice.dto.UserRequestDto;
import com.ecommerce.authservice.dto.UserResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "user-service"
)
public interface UserFeignClient {

    @GetMapping("/api/users/exists/{email}")
    Boolean existsByEmail(
            @PathVariable("email") String email
    );

    @GetMapping("/api/users/auth/{email}")
    UserAuthDto getUserForAuth(
            @PathVariable("email") String email
    );

    @PostMapping("/api/users")
    UserResponseDto registerUser(
            @RequestBody UserRequestDto request
    );


}
