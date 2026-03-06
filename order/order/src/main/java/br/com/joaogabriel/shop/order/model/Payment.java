package br.com.joaogabriel.shop.order.model;

import br.com.joaogabriel.shop.order.model.enums.PaymentType;

public class Payment {
    private String fake;
    private PaymentType type;

    public Payment() {}

    public Payment(String fake, PaymentType type) {
        this.fake = fake;
        this.type = type;
    }

    public String getFake() {
        return fake;
    }

    public void setFake(String fake) {
        this.fake = fake;
    }

    public PaymentType getType() {
        return type;
    }

    public void setType(PaymentType type) {
        this.type = type;
    }
}
