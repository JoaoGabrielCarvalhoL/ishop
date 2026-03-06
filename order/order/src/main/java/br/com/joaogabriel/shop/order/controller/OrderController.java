package br.com.joaogabriel.shop.order.controller;

import br.com.joaogabriel.shop.order.mapper.OrderMapper;
import br.com.joaogabriel.shop.order.model.Order;
import br.com.joaogabriel.shop.order.model.dto.CreateOrderDTO;
import br.com.joaogabriel.shop.order.model.dto.OrderResponse;
import br.com.joaogabriel.shop.order.model.dto.PaymentDTO;
import br.com.joaogabriel.shop.order.publisher.representation.OrderDetail;
import br.com.joaogabriel.shop.order.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<OrderResponse> save(@RequestBody CreateOrderDTO createOrderDTO) {
        Order order = OrderMapper.toOrder(createOrderDTO);
        OrderResponse saved = this.orderService.createOrder(order);
        return ResponseEntity.created(generateURI(saved.id()))
                .body(saved);
    }

    @PostMapping("/{id}/payment")
    public ResponseEntity<Void> pay(@PathVariable("id") Long id, @RequestBody PaymentDTO paymentDTO) {
        this.orderService.newPaymentAttempt(id, paymentDTO);
        return ResponseEntity.status(HttpStatus.OK)
                .build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDetail> findOrderById(@PathVariable("id") Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(this.orderService.fetchOrderById(id));
    }

    private URI generateURI(Long id) {
        return ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(id)
                .toUri();
    }
}
