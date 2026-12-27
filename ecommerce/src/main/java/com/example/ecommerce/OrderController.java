package com.example.ecommerce;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order place(@Valid @RequestBody OrderRequest request) { return service.place(request); }

    @GetMapping
    public List<Order> all(@RequestParam(name = "customerId", required = false) Long customerId) {
        return service.all(customerId);
    }

    @GetMapping("/{id}")
    public Order get(@PathVariable("id") Long id) { return service.get(id); }

    @PutMapping("/{id}/cancel")
    public Order cancel(@PathVariable("id") Long id) { return service.cancel(id); }
}
