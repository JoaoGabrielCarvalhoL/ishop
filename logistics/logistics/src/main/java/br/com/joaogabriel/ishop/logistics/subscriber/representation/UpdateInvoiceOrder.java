package br.com.joaogabriel.ishop.logistics.subscriber.representation;

import br.com.joaogabriel.ishop.logistics.model.PaymentStatus;

public record UpdateInvoiceOrder(
        Long id,
        PaymentStatus status,
        String urlNF
) {
}
