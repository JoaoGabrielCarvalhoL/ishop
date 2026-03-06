package br.com.joaogabriel.shop.customer.controller;

import br.com.joaogabriel.shop.customer.model.Customer;
import br.com.joaogabriel.shop.customer.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RequestMapping("/customers")
@RestController
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Customer> save(@RequestBody Customer customer) {
        Customer saved = this.customerService.save(customer);
        return ResponseEntity.created(generateUri(saved.getId()))
                .body(saved);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Customer> findById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(this.customerService.findById(id));
    }

    private URI generateUri(Long id) {
        return ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(id)
                .toUri();
    }
}
