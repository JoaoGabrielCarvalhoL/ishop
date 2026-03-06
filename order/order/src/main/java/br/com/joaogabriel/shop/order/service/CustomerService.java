package br.com.joaogabriel.shop.order.service;

import br.com.joaogabriel.shop.order.client.representation.CustomerResponse;

public interface CustomerService {

    CustomerResponse getCustomerById(Long customerId);
}
