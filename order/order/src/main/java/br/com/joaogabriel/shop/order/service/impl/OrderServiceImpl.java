package br.com.joaogabriel.shop.order.service.impl;

import br.com.joaogabriel.shop.order.client.BankServiceClient;
import br.com.joaogabriel.shop.order.client.representation.CustomerResponse;
import br.com.joaogabriel.shop.order.client.representation.ProductResponse;
import br.com.joaogabriel.shop.order.exception.BusinessException;
import br.com.joaogabriel.shop.order.exception.ResourceNotFoundException;
import br.com.joaogabriel.shop.order.mapper.OrderDetailMapper;
import br.com.joaogabriel.shop.order.mapper.OrderMapper;
import br.com.joaogabriel.shop.order.model.Order;
import br.com.joaogabriel.shop.order.model.OrderItem;
import br.com.joaogabriel.shop.order.model.Payment;
import br.com.joaogabriel.shop.order.model.dto.OrderResponse;
import br.com.joaogabriel.shop.order.model.dto.PaymentCallbackDTO;
import br.com.joaogabriel.shop.order.model.dto.PaymentDTO;
import br.com.joaogabriel.shop.order.model.enums.Status;
import br.com.joaogabriel.shop.order.publisher.PaymentPublisher;
import br.com.joaogabriel.shop.order.publisher.representation.OrderDetail;
import br.com.joaogabriel.shop.order.repository.OrderItemRepository;
import br.com.joaogabriel.shop.order.repository.OrderRepository;
import br.com.joaogabriel.shop.order.service.CustomerService;
import br.com.joaogabriel.shop.order.service.OrderService;
import br.com.joaogabriel.shop.order.service.ProductService;
import br.com.joaogabriel.shop.order.validator.OrderValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final OrderValidator orderValidator;
    private final BankServiceClient bankServiceClient;
    private final ProductService productService;
    private final CustomerService customerService;
    private final PaymentPublisher  paymentPublisher;
    private final Logger logger = LoggerFactory.getLogger(getClass().getName());

    public OrderServiceImpl(OrderRepository orderRepository, OrderItemRepository orderItemRepository,
                            OrderValidator orderValidator, BankServiceClient bankServiceClient,
                            ProductService productService, CustomerService customerService,
                            PaymentPublisher paymentPublisher) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.orderValidator = orderValidator;
        this.bankServiceClient = bankServiceClient;
        this.productService = productService;
        this.customerService = customerService;
        this.paymentPublisher = paymentPublisher;
    }

    public OrderResponse createOrder(Order order) {
        logger.info("Saving order into database. {}", order);
        this.orderValidator.validate(order);
        String key = this.bankServiceClient.requestPayment(order);
        logger.info("Payment requested. Key: {}", key);
        order.setPaymentKey(key);
        this.orderRepository.save(order);
        this.orderItemRepository.saveAll(order.getItems());
        return OrderMapper.toOrderResponse(order);
    }

    @Override
    public void updatePaymentStatus(PaymentCallbackDTO paymentCallbackDTO) {
        Order order = this.orderRepository.findById(paymentCallbackDTO.id())
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found into database."));

        if (!order.getPaymentKey().equals(paymentCallbackDTO.paymentKey())) {
            throw new BusinessException("The payment keys are not the same.");
        }

        if (Boolean.TRUE.equals(paymentCallbackDTO.status())) {
            order.setStatus(Status.PAID);
            findItemsByOrder(order);
            order.setCustomer(getCustomerByOrder(order));
            paymentPublisher.publish(order);
        } else {
            order.setStatus(Status.PAYMENT_ERROR);
            order.setObservations(paymentCallbackDTO.observations());
        }
        this.orderRepository.save(order);
    }

    @Override
    public void newPaymentAttempt(Long orderId, PaymentDTO paymentDTO) {
        Order order = this.orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found into database."));
        Payment payment = new Payment(paymentDTO.fake(), paymentDTO.type());
        order.setPayment(payment);
        order.setStatus(Status.COMPLETED);
        order.setObservations("Second payment attempt.");
        String key = this.bankServiceClient.requestPayment(order);
        order.setPaymentKey(key);
        this.orderRepository.save(order);
    }

    @Override
    public OrderDetail fetchOrderById(Long productId) {
        Order order = orderRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found into database."));
        return OrderDetailMapper.toOrderDetail(order, getCustomerByOrder(order), findItemsByOrder(order));
    }

    private CustomerResponse getCustomerByOrder(Order order) {
        return this.customerService.getCustomerById(order.getCustomerId());
    }

    private List<OrderItem> findItemsByOrder(Order order) {
        List<OrderItem> items = orderItemRepository.findByOrder(order);
        order.setItems(items);
        order.getItems().forEach(this::getProductsById);
        return items;
    }

    private void getProductsById(OrderItem orderItem) {
        ProductResponse product = this.productService.getProductById(orderItem.getProductId());
        orderItem.setNameProduct(product.name());
    }
}
