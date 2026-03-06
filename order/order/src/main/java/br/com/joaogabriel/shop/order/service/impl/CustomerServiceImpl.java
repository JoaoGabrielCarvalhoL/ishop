package br.com.joaogabriel.shop.order.service.impl;

import br.com.joaogabriel.shop.order.client.CustomersClient;
import br.com.joaogabriel.shop.order.client.representation.CustomerResponse;
import br.com.joaogabriel.shop.order.exception.BusinessException;
import br.com.joaogabriel.shop.order.service.CustomerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomersClient  customersClient;
    private final Logger logger = LoggerFactory.getLogger(CustomerServiceImpl.class);

    public CustomerServiceImpl(CustomersClient customersClient) {
        this.customersClient = customersClient;
    }

    @Override
    public CustomerResponse getCustomerById(Long customerId) {
        logger.info("CustomerService getCustomerById customerId={}", customerId);
        ResponseEntity<CustomerResponse> response = this.customersClient.findById(customerId);
        if (response.getStatusCode().is2xxSuccessful()) {
            return response.getBody();
        } else {
            throw new BusinessException("Customer not found. Id: " + customerId);
        }

    }
}
