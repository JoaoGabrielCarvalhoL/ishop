package br.com.joaogabriel.ishop.invoicing.publisher;

import br.com.joaogabriel.ishop.invoicing.model.Order;
import br.com.joaogabriel.ishop.invoicing.model.enums.PaymentStatus;
import br.com.joaogabriel.ishop.invoicing.publisher.representation.UpdatePaymentOrderStatus;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class InvoicePublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;
    private final String topic;

    public InvoicePublisher(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper objectMapper,
                            @Value("${ishop.config.kafka.topics.invoiced-orders}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
        this.topic = topic;
    }

    public void publish(Order order, String urlNF) {
        if (urlNF == null) {
            throw new IllegalArgumentException("url is null");
        }
        UpdatePaymentOrderStatus updatePaymentOrderStatus =
                new UpdatePaymentOrderStatus(order.id(), PaymentStatus.INVOICED, urlNF);
        String data = this.objectMapper.writeValueAsString(updatePaymentOrderStatus);
        this.kafkaTemplate.send(this.topic, "invoiced-orders-data", data);
    }
}
