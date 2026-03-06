package br.com.joaogabriel.shop.order.publisher.representation;

import br.com.joaogabriel.shop.order.model.enums.Status;

import java.math.BigDecimal;
import java.util.List;

public record OrderDetail(
        Long id,
        Long customerId,
        String name,
        String document,
        String street,
        String houseNumber,
        String neighborhood,
        String email,
        String cellphone,
        String date,
        BigDecimal total,
        Status status,
        String tracking,
        List<OrderItemDetail> items
) {
}
