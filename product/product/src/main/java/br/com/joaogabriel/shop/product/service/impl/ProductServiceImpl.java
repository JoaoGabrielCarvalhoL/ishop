package br.com.joaogabriel.shop.product.service.impl;

import br.com.joaogabriel.shop.product.exception.BusinessException;
import br.com.joaogabriel.shop.product.model.Product;
import br.com.joaogabriel.shop.product.repository.ProductRepository;
import br.com.joaogabriel.shop.product.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final Logger logger = LoggerFactory.getLogger(getClass().getName());

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product save(Product product) {
        logger.info("Saving product into database. {}", product);
        return this.productRepository.save(product);
    }

    @Override
    public Product findById(Long id) {
        logger.info("Getting product by id: {}", id);
        return this.productRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Resource not found indo database. Id: " + id));
    }
}
