package br.com.joaogabriel.shop.order.client;

import br.com.joaogabriel.shop.order.model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class BankServiceClient {

    private final Logger logger = LoggerFactory.getLogger(getClass().getName());

    public String requestPayment(Order order) {
        logger.info("Request payment to order: {}", order);
        return UUID.randomUUID().toString();
    }
}
