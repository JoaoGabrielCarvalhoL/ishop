package br.com.joaogabriel.ishop.logistics.model;

public record OrderSubmissionUpdate(
        Long id,
        PaymentStatus status,
        String trackingId

) {
}
