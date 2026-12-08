package com.example.prac7restapi.controller;

import com.example.prac7restapi.dto.UserRegisterDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> register(
            @Valid @RequestBody UserRegisterDto dto) {

        return Map.of(
                "message", "Пользователь успешно зарегистрирован",
                "username", dto.username()
        );
    }
}
