package br.com.joaogabriel.shop.order.model.builder;

import br.com.joaogabriel.shop.order.model.Order;
import br.com.joaogabriel.shop.order.model.OrderItem;

import java.math.BigDecimal;

public final class OrderItemBuilder {
    private Long id;
    private Order order;
    private Long productId;
    private Integer amount;
    private BigDecimal unitPrice;

    private OrderItemBuilder() {
    }

    public static OrderItemBuilder anOrderItem() {
        return new OrderItemBuilder();
    }

    public OrderItemBuilder id(Long id) {
        this.id = id;
        return this;
    }

    public OrderItemBuilder order(Order order) {
        this.order = order;
        return this;
    }

    public OrderItemBuilder productId(Long productId) {
        this.productId = productId;
        return this;
    }

    public OrderItemBuilder amount(Integer amount) {
        this.amount = amount;
        return this;
    }

    public OrderItemBuilder unitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
        return this;
    }

    public OrderItem build() {
        OrderItem orderItem = new OrderItem();
        orderItem.setId(id);
        orderItem.setOrder(order);
        orderItem.setProductId(productId);
        orderItem.setAmount(amount);
        orderItem.setUnitPrice(unitPrice);
        return orderItem;
    }
}
