package br.com.joaogabriel.shop.order.client.representation;

public record CustomerResponse(
        Long id,
        String name,
        String document,
        String street,
        String houseNumber,
        String neighborhood,
        String email,
        String cellphone
) {
}
