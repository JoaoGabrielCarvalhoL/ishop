package br.com.joaogabriel.shop.order.mapper;

import br.com.joaogabriel.shop.order.model.OrderItem;
import br.com.joaogabriel.shop.order.model.builder.OrderItemBuilder;
import br.com.joaogabriel.shop.order.model.dto.OrderItemDTO;

import java.util.List;

public class OrderItemMapper {

    private OrderItemMapper() {}

    public static OrderItem toOrderItem(OrderItemDTO orderItemDTO) {
        return OrderItemBuilder.anOrderItem()
                .productId(orderItemDTO.productId())
                .amount(orderItemDTO.amount())
                .unitPrice(orderItemDTO.unitPrice())
                .build();
    }

    public static List<OrderItem> toOrderItems(List<OrderItemDTO> list) {
        return list.stream()
                .map(OrderItemMapper::toOrderItem)
                .toList();
    }
}
