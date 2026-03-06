package br.com.joaogabriel.ishop.invoicing.model;

public record Customer(
        String name,
        String document,
        String street,
        String houseNumber,
        String neighborhood,
        String mail,
        String cellphone
) {
}
