package br.com.joaogabriel.ishop.invoicing.model;

import java.math.BigDecimal;

public class OrderItem {
    private Long id;
    private String description;
    private BigDecimal unitPrice;
    private Integer amount;

    public OrderItem() {}

    public OrderItem(Long id, String description, BigDecimal unitPrice, Integer amount) {
        this.id = id;
        this.description = description;
        this.unitPrice = unitPrice;
        this.amount = amount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    public BigDecimal getTotal() {
        return unitPrice.multiply(BigDecimal.valueOf(amount));
    }
}
