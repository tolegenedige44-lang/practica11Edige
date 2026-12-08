package com.example.prac7restapi.exception;

import com.example.prac7restapi.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;


import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage()));

        return ResponseEntity.badRequest().body(
                new ErrorResponse(
                        Instant.now(),
                        400,
                        "Validation Failed",
                        "Ошибка валидации",
                        request.getRequestURI(),
                        errors
                )
        );
    }

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(
            OrderNotFoundException ex,
            HttpServletRequest request) {

        return ResponseEntity.status(404).body(
                new ErrorResponse(
                        Instant.now(),
                        404,
                        "Not Found",
                        ex.getMessage(),
                        request.getRequestURI(),
                        null
                )
        );
    }

    @ExceptionHandler(InvalidDiscountException.class)
    public ResponseEntity<ErrorResponse> handleDiscount(
            InvalidDiscountException ex,
            HttpServletRequest request) {

        return ResponseEntity.status(422).body(
                new ErrorResponse(
                        Instant.now(),
                        422,
                        "Unprocessable Entity",
                        ex.getMessage(),
                        request.getRequestURI(),
                        null
                )
        );
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleInternalError(
            Exception ex, HttpServletRequest request) {

        ex.printStackTrace();

        ErrorResponse response = new ErrorResponse(
                Instant.now(),
                500,
                "Internal Server Error",
                "Внутренняя ошибка сервиса. Обратитесь к администратору",
                request.getRequestURI(),
                null
        );

        return ResponseEntity.status(500).body(response);
    }
}
