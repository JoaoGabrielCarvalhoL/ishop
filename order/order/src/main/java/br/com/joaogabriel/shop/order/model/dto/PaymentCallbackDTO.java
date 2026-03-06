package br.com.joaogabriel.shop.order.model.dto;

public record PaymentCallbackDTO(
        Long id,
        String paymentKey,
        Boolean status,
        String observations
) {
}
