package br.com.joaogabriel.shop.order.service;

import br.com.joaogabriel.shop.order.model.Order;
import br.com.joaogabriel.shop.order.model.dto.OrderResponse;
import br.com.joaogabriel.shop.order.model.dto.PaymentCallbackDTO;
import br.com.joaogabriel.shop.order.model.dto.PaymentDTO;
import br.com.joaogabriel.shop.order.publisher.representation.OrderDetail;

public interface OrderService {

    OrderResponse createOrder(final Order order);

    void updatePaymentStatus(PaymentCallbackDTO paymentCallbackDTO);

    void newPaymentAttempt(Long orderId, PaymentDTO paymentDTO);

    OrderDetail fetchOrderById(Long productId);
}
