package com.example.ecommerce;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record OrderRequest(
        @NotNull(message = "customerId is required") Long customerId,
        @NotEmpty(message = "At least one item is required") List<@Valid Item> items) {

    public record Item(
            @NotNull(message = "productId is required") Long productId,
            @NotNull(message = "quantity is required") @Min(value = 1, message = "quantity must be at least 1") Integer quantity) {
    }
}
