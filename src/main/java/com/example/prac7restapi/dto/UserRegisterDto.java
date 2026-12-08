package com.example.prac7restapi.dto;

import jakarta.validation.constraints.*;

public record UserRegisterDto(

        @NotBlank(message = "Имя обязательно")
        @Size(min = 3, max = 20, message = "Имя должно содержать от 3 до 20 символов")
        String username,

        @NotBlank(message = "Email обязателен")
        @Email(message = "Некорректный email")
        String email,

        @NotBlank(message = "Пароль обязателен")
        @Size(min = 8, message = "Пароль должен содержать минимум 8 символов")
        String password,

        @Min(value = 1900, message = "Год рождения не может быть меньше 1900")
        @Max(value = 2008, message = "Год рождения не может быть больше 2008")
        int birthYear

) {}
