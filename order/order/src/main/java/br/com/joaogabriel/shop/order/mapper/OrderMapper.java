package br.com.joaogabriel.shop.order.mapper;

import br.com.joaogabriel.shop.order.model.Order;
import br.com.joaogabriel.shop.order.model.Payment;
import br.com.joaogabriel.shop.order.model.builder.OrderBuilder;
import br.com.joaogabriel.shop.order.model.dto.CreateOrderDTO;
import br.com.joaogabriel.shop.order.model.dto.OrderResponse;
import br.com.joaogabriel.shop.order.model.enums.Status;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderMapper {

    private OrderMapper() {}

    public static Order toOrder(CreateOrderDTO createOrderDTO) {
        BigDecimal total = getTotal(createOrderDTO);

        Order order = OrderBuilder.anOrder()
                .customerId(createOrderDTO.customerId())
                .payment(new Payment(createOrderDTO.payment().fake(), createOrderDTO.payment().type()))
                .items(OrderItemMapper.toOrderItems(createOrderDTO.items()))
                .orderDate(LocalDateTime.now())
                .status(Status.COMPLETED)
                .total(total)
                .build();

        OrderMapper.setupOrder(order);
        return order;
    }

    public static OrderResponse toOrderResponse(Order order) {
        return new OrderResponse(order.getId(), order.getCustomerId(), order.getOrderDate(), order.getTotal(),
                order.getPaymentKey(), order.getStatus(), order.getTrackingId(), order.getUrlNF());
    }

    private static BigDecimal getTotal(CreateOrderDTO createOrderDTO) {
        return createOrderDTO.items().stream()
                .map(item -> item.unitPrice().multiply(BigDecimal.valueOf(item.amount())))
                .reduce(BigDecimal.ZERO, BigDecimal::add).abs();
    }

    private static void setupOrder(Order order) {
        order.getItems().forEach(item -> item.setOrder(order));
    }

}
