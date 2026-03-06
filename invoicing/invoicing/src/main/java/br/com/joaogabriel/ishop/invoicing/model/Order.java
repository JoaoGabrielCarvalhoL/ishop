package br.com.joaogabriel.ishop.invoicing.model;

import java.math.BigDecimal;
import java.util.List;

public record Order(
        Long id,
        Customer customer,
        String data,
        BigDecimal total,
        List<OrderItem> items
) {
}
