package br.com.joaogabriel.shop.customer.repository;

import br.com.joaogabriel.shop.customer.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
