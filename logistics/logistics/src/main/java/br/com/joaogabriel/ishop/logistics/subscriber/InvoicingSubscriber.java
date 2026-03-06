package br.com.joaogabriel.ishop.logistics.subscriber;

import br.com.joaogabriel.ishop.logistics.exception.BusinessException;
import br.com.joaogabriel.ishop.logistics.service.OrderSubmissionService;
import br.com.joaogabriel.ishop.logistics.subscriber.representation.UpdateInvoiceOrder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class InvoicingSubscriber {

    private final Logger logger = LoggerFactory.getLogger(InvoicingSubscriber.class);
    private final ObjectMapper objectMapper;
    private final OrderSubmissionService orderSubmissionService;

    public InvoicingSubscriber(ObjectMapper objectMapper, OrderSubmissionService orderSubmissionService) {
        this.objectMapper = objectMapper;
        this.orderSubmissionService = orderSubmissionService;
    }

    @KafkaListener(groupId = "${spring.kafka.consumer.group-id}", topics = { "${ishop.config.kafka.topics.invoiced-orders}" })
    public void listen(String data) {
        logger.info("Received data from kafka: {}", data);
        try {
            UpdateInvoiceOrder order = objectMapper.readValue(data, UpdateInvoiceOrder.class);
            orderSubmissionService.send(order.id(), order.urlNF());
            logger.info("Order submission published: {}", order);
        } catch (Exception e) {
            throw new BusinessException("Failed to read/parse value from kafka", e);
        }

    }
}
