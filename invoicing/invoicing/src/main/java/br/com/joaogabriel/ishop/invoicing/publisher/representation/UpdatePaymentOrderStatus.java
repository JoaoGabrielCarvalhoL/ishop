package br.com.joaogabriel.ishop.invoicing.publisher.representation;

import br.com.joaogabriel.ishop.invoicing.model.enums.PaymentStatus;

public record UpdatePaymentOrderStatus(
        Long id,
        PaymentStatus status,
        String urlNF
) {
}
