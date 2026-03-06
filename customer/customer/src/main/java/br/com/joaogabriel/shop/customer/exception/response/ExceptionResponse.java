package br.com.joaogabriel.shop.customer.exception.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.util.Map;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
public record ExceptionResponse(
        String title,
        String message,
        Integer status,
        LocalDateTime timestamp,
        Map<String, String> errors) {
}
