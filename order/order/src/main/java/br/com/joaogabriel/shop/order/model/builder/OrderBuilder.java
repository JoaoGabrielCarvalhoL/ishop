package br.com.joaogabriel.shop.order.model.builder;

import br.com.joaogabriel.shop.order.model.Order;
import br.com.joaogabriel.shop.order.model.OrderItem;
import br.com.joaogabriel.shop.order.model.Payment;
import br.com.joaogabriel.shop.order.model.enums.Status;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public final class OrderBuilder {
    private Long id;
    private Long customerId;
    private LocalDateTime orderDate;
    private BigDecimal total;
    private String paymentKey;
    private String observations;
    private Status status;
    private String trackingId;
    private String urlNF;
    private Payment payment;
    private List<OrderItem> items;

    private OrderBuilder() {
    }

    public static OrderBuilder anOrder() {
        return new OrderBuilder();
    }

    public OrderBuilder id(Long id) {
        this.id = id;
        return this;
    }

    public OrderBuilder customerId(Long customerId) {
        this.customerId = customerId;
        return this;
    }

    public OrderBuilder orderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
        return this;
    }

    public OrderBuilder total(BigDecimal total) {
        this.total = total;
        return this;
    }

    public OrderBuilder paymentKey(String paymentKey) {
        this.paymentKey = paymentKey;
        return this;
    }

    public OrderBuilder observations(String observations) {
        this.observations = observations;
        return this;
    }

    public OrderBuilder status(Status status) {
        this.status = status;
        return this;
    }

    public OrderBuilder trackingId(String trackingId) {
        this.trackingId = trackingId;
        return this;
    }

    public OrderBuilder urlNF(String urlNF) {
        this.urlNF = urlNF;
        return this;
    }

    public OrderBuilder payment(Payment payment) {
        this.payment = payment;
        return this;
    }

    public OrderBuilder items(List<OrderItem> items) {
        this.items = items;
        return this;
    }

    public Order build() {
        Order order = new Order();
        order.setId(id);
        order.setCustomerId(customerId);
        order.setOrderDate(orderDate);
        order.setTotal(total);
        order.setPaymentKey(paymentKey);
        order.setObservations(observations);
        order.setStatus(status);
        order.setTrackingId(trackingId);
        order.setUrlNF(urlNF);
        order.setPayment(payment);
        order.setItems(items);
        return order;
    }
}
