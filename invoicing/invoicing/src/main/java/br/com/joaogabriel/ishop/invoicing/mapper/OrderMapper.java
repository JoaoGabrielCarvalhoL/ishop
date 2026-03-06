package br.com.joaogabriel.ishop.invoicing.mapper;

import br.com.joaogabriel.ishop.invoicing.model.Customer;
import br.com.joaogabriel.ishop.invoicing.model.Order;
import br.com.joaogabriel.ishop.invoicing.model.OrderItem;
import br.com.joaogabriel.ishop.invoicing.subscriber.representation.OrderDetail;

import java.util.List;

public class OrderMapper {

    private OrderMapper() {}

    public static Order toOrder(OrderDetail orderDetail) {
        Customer customer = new Customer(orderDetail.name(), orderDetail.document(), orderDetail.street(),
                orderDetail.houseNumber(), orderDetail.neighborhood(), orderDetail.email(), orderDetail.cellphone());

        List<OrderItem> list = orderDetail.items()
                .stream()
                .map(item -> {
                    return new OrderItem(item.orderId(), item.name(), item.unitPrice(), item.amount());
                }).toList();

        return new Order(orderDetail.id(), customer, orderDetail.date(),orderDetail.total(), list);
    }
}
