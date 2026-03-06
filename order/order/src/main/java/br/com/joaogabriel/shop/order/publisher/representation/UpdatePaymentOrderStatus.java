package br.com.joaogabriel.shop.order.publisher.representation;

import br.com.joaogabriel.shop.order.model.enums.Status;

public record UpdatePaymentOrderStatus(
        Long id,
        Status status,
        String urlNF,
        String trackingId
) {
}
