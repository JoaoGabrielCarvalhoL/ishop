package br.com.joaogabriel.shop.order.publisher.representation;

import java.math.BigDecimal;

public record OrderItemDetail(
        Long orderId,
        String name,
        Integer amount,
        BigDecimal unitPrice
) {

    public BigDecimal getTotalPrice() {
        return unitPrice.multiply(BigDecimal.valueOf(amount));
    }
}
