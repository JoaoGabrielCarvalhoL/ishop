package br.com.joaogabriel.shop.order.controller;

import br.com.joaogabriel.shop.order.model.dto.PaymentCallbackDTO;
import br.com.joaogabriel.shop.order.service.OrderService;
import br.com.joaogabriel.shop.order.util.GeneratorHMAC;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders/callback-payments")
public class PaymentCallbackController {

    private final OrderService orderService;
    private final String secret;

    public PaymentCallbackController(OrderService orderService,
                                     @Value("${ishop.orders.secret.key}") String secret) {
        this.orderService = orderService;
        this.secret = secret;

    }

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Void> updatePaymentStatus(@RequestBody PaymentCallbackDTO paymentCallbackDTO,
                                                    @RequestHeader(name = "apiKey") String apiKey) {
        if (!secret.equals(apiKey)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        this.orderService.updatePaymentStatus(paymentCallbackDTO);
        return ResponseEntity.status(HttpStatus.OK)
                .build();
    }
}
