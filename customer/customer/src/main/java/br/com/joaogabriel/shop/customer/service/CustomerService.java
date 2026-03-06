package br.com.joaogabriel.shop.customer.service;

import br.com.joaogabriel.shop.customer.model.Customer;

public interface CustomerService {

    Customer save(final Customer customer);

    Customer findById(final Long id);
}
