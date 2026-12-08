package com.example.prac7restapi.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;

public record OrderCreateRequest(

        @NotBlank(message = "Имя клиента обязательно")
        String customerName,

        @NotBlank(message = "Адрес доставки обязателен")
        String deliveryAddress,

        @NotEmpty(message = "Заказ должен содержать товары")
        List<@Valid OrderItemDto> items,

        @DecimalMin(value = "0.0")
        @DecimalMax(value = "100.0")
        double discountPercentage

) {}
