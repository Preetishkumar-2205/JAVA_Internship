package com.example.ecommerce;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo) { this.repo = repo; }

    public Product create(Product input) {
        Product p = new Product();
        copy(input, p);
        return repo.save(p);
    }

    public List<Product> all() { return repo.findAll(); }

    public Product get(Long id) {
        return repo.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
    }

    public Product update(Long id, Product input) {
        Product p = get(id);
        copy(input, p);
        return repo.save(p);
    }

    public void delete(Long id) { repo.delete(get(id)); }

    private void copy(Product from, Product to) {
        to.setName(from.getName());
        to.setPrice(from.getPrice());
        to.setStock(from.getStock());
    }
}
