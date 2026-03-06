package br.com.joaogabriel.shop.customer.service.impl;

import br.com.joaogabriel.shop.customer.exception.BusinessException;
import br.com.joaogabriel.shop.customer.model.Customer;
import br.com.joaogabriel.shop.customer.repository.CustomerRepository;
import br.com.joaogabriel.shop.customer.service.CustomerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final Logger logger = LoggerFactory.getLogger(getClass().getName());

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer save(Customer customer) {
        logger.info("Saving product into database. {}", customer);
        return this.customerRepository.save(customer);
    }

    @Override
    public Customer findById(Long id) {
        logger.info("Getting product by id: {}", id);
        return this.customerRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Resource not found indo database. Id: " + id));
    }
}
