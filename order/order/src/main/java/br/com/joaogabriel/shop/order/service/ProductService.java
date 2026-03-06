package br.com.joaogabriel.shop.order.service;

import br.com.joaogabriel.shop.order.client.representation.ProductResponse;

public interface ProductService {

    ProductResponse getProductById(Long productId);
}
