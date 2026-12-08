package com.example.prac7restapi.dto;

import jakarta.validation.constraints.*;

public record OrderItemDto(

        @NotBlank(message = "Название товара обязательно")
        String productName,

        @Positive(message = "Количество должно быть больше нуля")
        int quantity,

        @Positive(message = "Цена должна быть больше нуля")
        double price

) {}
