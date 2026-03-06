package br.com.joaogabriel.shop.order.publisher;

import br.com.joaogabriel.shop.order.exception.BusinessException;
import br.com.joaogabriel.shop.order.publisher.representation.UpdatePaymentOrderStatus;
import br.com.joaogabriel.shop.order.service.OrderStatusService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class OrderStatusUpdateSubscriber {

    private final OrderStatusService orderStatusService;
    private final ObjectMapper objectMapper;
    private final Logger logger = LoggerFactory.getLogger(OrderStatusUpdateSubscriber.class);

    public OrderStatusUpdateSubscriber(OrderStatusService orderStatusService,
                                       ObjectMapper objectMapper) {
        this.orderStatusService = orderStatusService;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(groupId = "${spring.kafka.consumer.group-id}",
        topics = { "ishop.config.kafka.topics.orders-invoiced",
                "ishop.config.kafka.topics.orders-shipped" })
    public void receiveOrderStatusUpdate(String payload) {
        logger.info("Received order status update from Kafka. Payload: {}", payload);
        try {
            UpdatePaymentOrderStatus updatePaymentOrderStatus = objectMapper.readValue(payload, UpdatePaymentOrderStatus.class);
            orderStatusService.updateStatus(updatePaymentOrderStatus);
            logger.info("Order status updated successfully");
        } catch (Exception e) {
            throw new BusinessException("Failed to update status.", e);
        }


    }
}
