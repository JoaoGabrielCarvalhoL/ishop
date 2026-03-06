package br.com.joaogabriel.shop.order.handler;

import br.com.joaogabriel.shop.order.exception.ResourceUnavailableException;
import br.com.joaogabriel.shop.order.exception.response.ExceptionResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Collections;

@RestControllerAdvice
public class IShopOrderExceptionHandler {

    @ExceptionHandler(ResourceUnavailableException.class)
    public ResponseEntity<ExceptionResponse> handleResourceNotFoundException(ResourceUnavailableException exception) {
        ExceptionResponse response = new ExceptionResponse("Not Found", exception.getMessage(),
                HttpStatus.UNPROCESSABLE_CONTENT.value(), LocalDateTime.now(), Collections.emptyMap());
        return new ResponseEntity<>(response, HttpStatus.UNPROCESSABLE_CONTENT);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleException(Exception exception) {
        ExceptionResponse response = new ExceptionResponse("Internal Server Error", exception.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(), LocalDateTime.now(), Collections.emptyMap());
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
