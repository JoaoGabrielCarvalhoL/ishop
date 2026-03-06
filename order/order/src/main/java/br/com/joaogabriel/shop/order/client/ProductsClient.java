package br.com.joaogabriel.shop.order.client;

import br.com.joaogabriel.shop.order.client.representation.ProductResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "products", url = "${ishop.orders.clients.products.url}")
public interface ProductsClient {

    @GetMapping("/{id}")
    ResponseEntity<ProductResponse> findById(@PathVariable Long id);
}
