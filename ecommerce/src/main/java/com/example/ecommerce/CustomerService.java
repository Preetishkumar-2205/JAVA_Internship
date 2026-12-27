package com.example.ecommerce;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CustomerService {
    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) { this.repo = repo; }

    public Customer create(Customer input) {
        Customer c = new Customer();
        c.setName(input.getName());
        c.setEmail(input.getEmail());
        return repo.save(c);
    }

    public List<Customer> all() { return repo.findAll(); }

    public Customer get(Long id) {
        return repo.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
    }
}
