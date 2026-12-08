package com.example.prac7restapi.service;

import com.example.prac7restapi.dto.OrderCreateRequest;
import com.example.prac7restapi.exception.InvalidDiscountException;
import com.example.prac7restapi.exception.OrderNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public String createOrder(OrderCreateRequest request) {

        if (request.discountPercentage() > 50) {
            throw new InvalidDiscountException("Скидка превышает лимит");
        }

        return "Заказ успешно создан для " + request.customerName();
    }

    public String getOrder(Long id) {
        if (id != 1) {
            throw new OrderNotFoundException("Заказ не найден");
        }

        return "Заказ №" + id;
    }
}
