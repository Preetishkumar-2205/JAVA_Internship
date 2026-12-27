package com.example.ecommerce;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService service;

    public CustomerController(CustomerService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Customer create(@Valid @RequestBody Customer customer) { return service.create(customer); }

    @GetMapping
    public List<Customer> all() { return service.all(); }

    @GetMapping("/{id}")
    public Customer get(@PathVariable("id") Long id) { return service.get(id); }
}
