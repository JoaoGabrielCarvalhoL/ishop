package br.com.joaogabriel.shop.order.client;

import br.com.joaogabriel.shop.order.client.representation.CustomerResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customers", url = "${ishop.orders.clients.customers.url}")
public interface CustomersClient {

    @GetMapping("/{id}")
    ResponseEntity<CustomerResponse> findById(@PathVariable Long id);
}
