package br.com.joaogabriel.shop.order.model.dto;

import br.com.joaogabriel.shop.order.model.enums.Status;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record OrderResponse(
        Long id,
        Long customerId,
        LocalDateTime orderDate,
        BigDecimal total,
        String paymentKey,
        Status status,
        String trackingId,
        String urlNF
) {
}
