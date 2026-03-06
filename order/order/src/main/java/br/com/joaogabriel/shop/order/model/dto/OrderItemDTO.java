package br.com.joaogabriel.shop.order.model.dto;

import java.math.BigDecimal;

public record OrderItemDTO(
        Long productId,
        Integer amount,
        BigDecimal unitPrice
) {
}
