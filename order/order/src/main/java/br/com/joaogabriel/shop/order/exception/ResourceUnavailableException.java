package br.com.joaogabriel.shop.order.exception;

public class ResourceUnavailableException extends RuntimeException {

    public ResourceUnavailableException(String message, Throwable throwable) {
        super(message, throwable);
    }
}
