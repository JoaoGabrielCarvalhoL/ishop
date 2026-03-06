package br.com.joaogabriel.shop.order.validator;

import br.com.joaogabriel.shop.order.client.CustomersClient;
import br.com.joaogabriel.shop.order.client.ProductsClient;
import br.com.joaogabriel.shop.order.client.representation.CustomerResponse;
import br.com.joaogabriel.shop.order.client.representation.ProductResponse;
import br.com.joaogabriel.shop.order.exception.ResourceUnavailableException;
import br.com.joaogabriel.shop.order.model.Order;
import br.com.joaogabriel.shop.order.model.OrderItem;
import feign.FeignException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class OrderValidator {

    private final ProductsClient productsClient;
    private final CustomersClient customersClient;
    private final Logger logger = LoggerFactory.getLogger(getClass().getName());

    public OrderValidator(ProductsClient productsClient, CustomersClient customersClient) {
        this.productsClient = productsClient;
        this.customersClient = customersClient;
    }

    public void validate(Order order) {
        customerValidate(order.getCustomerId());
        order.getItems().forEach(this::itemValidate);
    }

    private void customerValidate(Long id) {
        try {
            ResponseEntity<CustomerResponse> response = customersClient.findById(id);
            CustomerResponse customer = response.getBody();
            logger.info("Customer available. {}", customer);
        } catch (FeignException.NotFound ex) {
            logger.info("Customer unavailable. Id: {}", id);
            throw new ResourceUnavailableException("Resource unavailable.", ex);
        }
    }

    private void itemValidate(OrderItem item) {
        try {
            ResponseEntity<ProductResponse> product = productsClient.findById(item.getProductId());
            logger.info("Product available. {}", product);
        } catch (FeignException.NotFound ex) {
            logger.info("Product unavailable. Id: {}", item.getId());
            throw new ResourceUnavailableException("Resource unavailable.", ex);
        }
    }
}
