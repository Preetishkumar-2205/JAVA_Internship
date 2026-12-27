package com.example.ecommerce;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, Object> home() {
        return Map.of(
                "project", "E-commerce Backend API",
                "status", "running",
                "endpoints", new String[]{"/api/customers", "/api/products", "/api/orders"});
    }
}
