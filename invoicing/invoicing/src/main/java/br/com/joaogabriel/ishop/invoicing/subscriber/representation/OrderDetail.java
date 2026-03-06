package br.com.joaogabriel.ishop.invoicing.subscriber.representation;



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
        List<OrderItemDetail> items
) {
}
