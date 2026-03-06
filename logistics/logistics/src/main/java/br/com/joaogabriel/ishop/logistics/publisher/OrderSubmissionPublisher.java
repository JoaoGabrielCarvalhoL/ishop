package br.com.joaogabriel.ishop.logistics.publisher;

import br.com.joaogabriel.ishop.logistics.exception.BusinessException;
import br.com.joaogabriel.ishop.logistics.model.OrderSubmissionUpdate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class OrderSubmissionPublisher {

    private final ObjectMapper objectMapper;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final Logger logger = LoggerFactory.getLogger(OrderSubmissionPublisher.class);
    private final String topic;

    public OrderSubmissionPublisher(ObjectMapper objectMapper,
                                    KafkaTemplate<String, String> kafkaTemplate,
                                    @Value("${ishop.config.kafka.topics.shipped-orders}") String topic) {
        this.objectMapper = objectMapper;
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void send(OrderSubmissionUpdate orderSubmissionUpdate) {
        logger.info("Publishing order: {}", orderSubmissionUpdate);

        try {
            String payload = objectMapper.writeValueAsString(orderSubmissionUpdate);
            kafkaTemplate.send(topic, "shipped-order", payload);
            logger.info("Order submission published: {}", orderSubmissionUpdate);
        } catch (Exception e) {
            throw new BusinessException("Failed to send order submission update", e);
        }

    }
}
