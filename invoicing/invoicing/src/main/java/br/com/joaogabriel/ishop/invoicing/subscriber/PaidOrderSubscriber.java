package br.com.joaogabriel.ishop.invoicing.subscriber;

import br.com.joaogabriel.ishop.invoicing.exception.BusinessException;
import br.com.joaogabriel.ishop.invoicing.mapper.OrderMapper;
import br.com.joaogabriel.ishop.invoicing.model.Order;
import br.com.joaogabriel.ishop.invoicing.service.GeneratorNFService;
import br.com.joaogabriel.ishop.invoicing.subscriber.representation.OrderDetail;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class PaidOrderSubscriber {

    private final Logger logger = LoggerFactory.getLogger(PaidOrderSubscriber.class);
    private final GeneratorNFService generatorNFService;
    private final ObjectMapper objectMapper;

    public PaidOrderSubscriber(GeneratorNFService generatorNFService, ObjectMapper objectMapper) {
        this.generatorNFService = generatorNFService;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(groupId = "ishop-invoice",
            topics = "${ishop.config.kafka.topics.paid-orders}")
    public void listen(String json) {
        try {
            logger.info("Received paid orders from kafka");
            OrderDetail orderDetail = objectMapper.readValue(json, OrderDetail.class);
            Order order = OrderMapper.toOrder(orderDetail);
            this.generatorNFService.generate(order);
        } catch (Exception e) {
            throw new BusinessException("Failed to obtain data from bucket.", e);
        }
    }
}
