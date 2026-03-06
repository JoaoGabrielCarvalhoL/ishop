package br.com.joaogabriel.shop.order.mapper;

import br.com.joaogabriel.shop.order.client.representation.CustomerResponse;
import br.com.joaogabriel.shop.order.client.representation.ProductResponse;
import br.com.joaogabriel.shop.order.model.Order;
import br.com.joaogabriel.shop.order.model.OrderItem;
import br.com.joaogabriel.shop.order.publisher.representation.OrderDetail;
import br.com.joaogabriel.shop.order.publisher.representation.OrderItemDetail;

import java.util.List;

public class OrderDetailMapper {

    private OrderDetailMapper() {}

    public static OrderDetail toOrderDetail(Order order, CustomerResponse customer, List<OrderItem> orderItems) {
        return new OrderDetail(
                order.getId(),
                order.getCustomerId(),
                customer.name(),
                customer.document(),
                customer.street(),
                customer.houseNumber(),
                customer.neighborhood(),
                customer.email(),
                customer.cellphone(),
                order.getOrderDate().toString(),
                order.getTotal(),
                order.getStatus(),
                order.getTrackingId(),
                orderItems.stream().map(OrderDetailMapper::toOrderItem).toList());
    }

    private static OrderItemDetail toOrderItem(OrderItem item) {
        return new OrderItemDetail(
              item.getOrder().getId(),item.getNameProduct(),
              item.getAmount(),
              item.getUnitPrice()
        );
    }

}
