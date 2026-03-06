package br.com.joaogabriel.shop.order.repository;

import br.com.joaogabriel.shop.order.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
