package br.com.joaogabriel.shop.customer.model.builder;

import br.com.joaogabriel.shop.customer.model.Customer;

public final class CustomerBuilder {
    private Long id;
    private String name;
    private String document;
    private String street;
    private String houseNumber;
    private String neighborhood;
    private String email;
    private String cellphone;

    private CustomerBuilder() {
    }

    public static CustomerBuilder aCustomer() {
        return new CustomerBuilder();
    }

    public CustomerBuilder withId(Long id) {
        this.id = id;
        return this;
    }

    public CustomerBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public CustomerBuilder withDocument(String document) {
        this.document = document;
        return this;
    }

    public CustomerBuilder withStreet(String street) {
        this.street = street;
        return this;
    }

    public CustomerBuilder withHouseNumber(String houseNumber) {
        this.houseNumber = houseNumber;
        return this;
    }

    public CustomerBuilder withNeighborhood(String neighborhood) {
        this.neighborhood = neighborhood;
        return this;
    }

    public CustomerBuilder withEmail(String email) {
        this.email = email;
        return this;
    }

    public CustomerBuilder withCellphone(String cellphone) {
        this.cellphone = cellphone;
        return this;
    }

    public Customer build() {
        Customer customer = new Customer();
        customer.setId(id);
        customer.setName(name);
        customer.setDocument(document);
        customer.setStreet(street);
        customer.setHouseNumber(houseNumber);
        customer.setNeighborhood(neighborhood);
        customer.setEmail(email);
        customer.setCellphone(cellphone);
        return customer;
    }
}
