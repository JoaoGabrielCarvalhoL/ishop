package br.com.joaogabriel.shop.product.model.builder;

import br.com.joaogabriel.shop.product.model.Product;

import java.math.BigDecimal;

public final class ProductBuilder {
    private Long id;
    private String name;
    private BigDecimal unitPrice;

    private ProductBuilder() {
    }

    public static ProductBuilder aProduct() {
        return new ProductBuilder();
    }

    public ProductBuilder withId(Long id) {
        this.id = id;
        return this;
    }

    public ProductBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public ProductBuilder withUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
        return this;
    }

    public Product build() {
        Product product = new Product();
        product.setId(id);
        product.setName(name);
        product.setUnitPrice(unitPrice);
        return product;
    }
}
