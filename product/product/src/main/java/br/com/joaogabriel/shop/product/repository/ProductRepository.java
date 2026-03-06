package br.com.joaogabriel.shop.product.repository;

import br.com.joaogabriel.shop.product.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
