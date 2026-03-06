package br.com.joaogabriel.shop.order.model.dto;

import java.util.List;

public record CreateOrderDTO(
        Long customerId,
        PaymentDTO payment,
        List<OrderItemDTO> items
) {
}
/**
 *
 *  {
 *     "customerId": 1,
 *     "payment": {
 *         "fake": "VISA",
 *         "type": "PIX"
 *     },
 *     "items": [
 *         {
 *             "productId": 1,
 *             "amount": 1,
 *             "unitPrice": 50.00
 *         }
 *     ]
 *
 * }
 *
 *
 * */