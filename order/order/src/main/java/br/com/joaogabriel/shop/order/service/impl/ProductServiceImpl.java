package br.com.joaogabriel.shop.order.service.impl;

import br.com.joaogabriel.shop.order.client.ProductsClient;
import br.com.joaogabriel.shop.order.client.representation.ProductResponse;
import br.com.joaogabriel.shop.order.exception.BusinessException;
import br.com.joaogabriel.shop.order.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductsClient  productsClient;
    private final Logger logger = LoggerFactory.getLogger(ProductServiceImpl.class);

    public ProductServiceImpl(ProductsClient productsClient) {
        this.productsClient = productsClient;
    }

    @Override
    public ProductResponse getProductById(Long productId) {
        logger.info("ProductService getProductById productId={}", productId);
        ResponseEntity<ProductResponse> response = this.productsClient.findById(productId);
        if (response.getStatusCode().is2xxSuccessful()) {
            return response.getBody();
        } else {
            throw new BusinessException("Customer not found. Id: " + productId);
        }
    }
}
