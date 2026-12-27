package com.example.ecommerce;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class OrderService {
    private final OrderRepository orders;
    private final CustomerRepository customers;
    private final ProductRepository products;

    public OrderService(OrderRepository orders, CustomerRepository customers, ProductRepository products) {
        this.orders = orders;
        this.customers = customers;
        this.products = products;
    }

    // One transaction: if any item fails, the stock changes and the order are rolled back
    @Transactional
    public Order place(OrderRequest request) {
        Customer customer = customers.findById(request.customerId()).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));

        Order order = new Order();
        order.setCustomer(customer);
        BigDecimal total = BigDecimal.ZERO;

        for (OrderRequest.Item item : request.items()) {
            Product product = products.findById(item.productId()).orElseThrow(
                    () -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                            "Product " + item.productId() + " not found"));

            if (product.getStock() < item.quantity()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Not enough stock for " + product.getName());
            }
            product.setStock(product.getStock() - item.quantity());

            OrderItem line = new OrderItem();
            line.setProduct(product);
            line.setQuantity(item.quantity());
            line.setPrice(product.getPrice());
            order.addItem(line);

            total = total.add(product.getPrice().multiply(BigDecimal.valueOf(item.quantity())));
        }
        order.setTotal(total);
        return orders.save(order);
    }

    public List<Order> all(Long customerId) {
        return customerId == null ? orders.findAll() : orders.findByCustomerId(customerId);
    }

    public Order get(Long id) {
        return orders.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
    }

    @Transactional
    public Order cancel(Long id) {
        Order order = get(id);
        if ("CANCELLED".equals(order.getStatus())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Order is already cancelled");
        }
        for (OrderItem line : order.getItems()) {
            Product product = line.getProduct();
            product.setStock(product.getStock() + line.getQuantity()); // put stock back
        }
        order.setStatus("CANCELLED");
        return orders.save(order);
    }
}
