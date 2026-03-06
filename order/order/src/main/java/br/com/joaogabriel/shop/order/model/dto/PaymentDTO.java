package br.com.joaogabriel.shop.order.model.dto;

import br.com.joaogabriel.shop.order.model.enums.PaymentType;

public record PaymentDTO(
        String fake,
        PaymentType type
) {
}
