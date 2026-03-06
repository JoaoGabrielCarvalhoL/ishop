package br.com.joaogabriel.ishop.invoicing.subscriber.representation;

import java.math.BigDecimal;

public record OrderItemDetail(
        Long orderId,
        String name,
        Integer amount,
        BigDecimal unitPrice,
        BigDecimal total
) {
    
}
