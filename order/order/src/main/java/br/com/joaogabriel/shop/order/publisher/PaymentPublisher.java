package br.com.joaogabriel.shop.order.publisher;

import br.com.joaogabriel.shop.order.model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Component
public class PaymentPublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final Logger logger = LoggerFactory.getLogger(PaymentPublisher.class);
    private final ObjectMapper objectMapper;
    private final String topic;

    public PaymentPublisher(KafkaTemplate<String, String> kafkaTemplate,
                            @Value("${ishop.config.kafka.topics.orders-paid}") String topic,
                            ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
        this.objectMapper = objectMapper;
    }

    public void publish(Order order) {
        logger.info("Publishing order {} to topic {}", order, topic);
        try {
            String data = this.objectMapper.writeValueAsString(order);
            kafkaTemplate.send(topic, "data", data);
        } catch(JacksonException jacksonException)  {
            logger.error("Error serializing order {}", order, jacksonException);
        }
    }
}
