package br.com.joaogabriel.ishop.logistics.service.impl;

import br.com.joaogabriel.ishop.logistics.model.OrderSubmissionUpdate;
import br.com.joaogabriel.ishop.logistics.model.PaymentStatus;
import br.com.joaogabriel.ishop.logistics.publisher.OrderSubmissionPublisher;
import br.com.joaogabriel.ishop.logistics.service.OrderSubmissionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

@Service
public class OrderSubmissionServiceImpl implements OrderSubmissionService {

    private final Logger logger = LoggerFactory.getLogger(OrderSubmissionServiceImpl.class);
    private final OrderSubmissionPublisher orderSubmissionPublisher;

    public OrderSubmissionServiceImpl(OrderSubmissionPublisher orderSubmissionPublisher) {
        this.orderSubmissionPublisher = orderSubmissionPublisher;
    }

    @Override
    public void send(Long orderId, String urlNF) {
        logger.info("Sending order submission to kafka: {}", orderId);
        OrderSubmissionUpdate orderSubmissionUpdate =
                new OrderSubmissionUpdate(orderId, PaymentStatus.SHIPPED, generateTrackingId());
        this.orderSubmissionPublisher.send(orderSubmissionUpdate);
    }

    private String generateTrackingId() {
        final char[] seed = new char[] {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O',
                'P', 'Q','R','S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z' };
        Random random = new Random();
        int first = random.nextInt(seed.length);
        int second = random.nextInt(seed.length);
        return String.format("%s%s-%s-%s", seed[first], seed[second], UUID.randomUUID(), LocalDateTime.now());
    }
}
