package br.com.joaogabriel.shop.customer.handler;


import br.com.joaogabriel.shop.customer.exception.BusinessException;
import br.com.joaogabriel.shop.customer.exception.response.ExceptionResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Collections;

@RestControllerAdvice
public class IShopCustomerExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ExceptionResponse> handleResourceNotFoundException(BusinessException exception) {
        ExceptionResponse response = new ExceptionResponse("Not Found", exception.getMessage(),
                HttpStatus.NOT_FOUND.value(), LocalDateTime.now(), Collections.emptyMap());
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleException(Exception exception) {
        ExceptionResponse response = new ExceptionResponse("Internal Server Error", exception.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(), LocalDateTime.now(), Collections.emptyMap());
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
