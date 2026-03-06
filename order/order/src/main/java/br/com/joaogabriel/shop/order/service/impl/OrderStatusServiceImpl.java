package br.com.joaogabriel.shop.order.service.impl;

import br.com.joaogabriel.shop.order.exception.ResourceNotFoundException;
import br.com.joaogabriel.shop.order.model.Order;
import br.com.joaogabriel.shop.order.model.enums.Status;
import br.com.joaogabriel.shop.order.publisher.representation.UpdatePaymentOrderStatus;
import br.com.joaogabriel.shop.order.repository.OrderRepository;
import br.com.joaogabriel.shop.order.service.OrderStatusService;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class OrderStatusServiceImpl implements OrderStatusService {

    private final Logger logger = LoggerFactory.getLogger(OrderStatusServiceImpl.class);
    private final OrderRepository orderRepository;

    public OrderStatusServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional
    @Override
    public void updateStatus(UpdatePaymentOrderStatus updatePaymentOrderStatus) {
        Order order = this.orderRepository
                .findById(updatePaymentOrderStatus.id())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found into database. Id: " + updatePaymentOrderStatus.id()));
        order.setStatus(updatePaymentOrderStatus.status());
        order.setTrackingId(updatePaymentOrderStatus.trackingId());
        if (updatePaymentOrderStatus.urlNF() != null) {
            order.setUrlNF(updatePaymentOrderStatus.urlNF());
        }
        logger.info("Order status updated successfully");
    }
}
