package br.com.joaogabriel.shop.product.service;

import br.com.joaogabriel.shop.product.model.Product;

public interface ProductService {

    Product save(final Product product);

    Product findById(final Long id);
}
