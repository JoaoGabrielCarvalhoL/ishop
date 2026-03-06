package br.com.joaogabriel.shop.order.client.representation;

import java.math.BigDecimal;

public record ProductResponse(Long id,
                              String name,
                              BigDecimal unitPrice) {
}

