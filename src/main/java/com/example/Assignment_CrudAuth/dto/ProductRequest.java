package com.example.Assignment_CrudAuth.dto;

import jakarta.validation.constraints.NotBlank;

public record ProductRequest(
        @NotBlank(message = "Product name is required")
        String productName
) {}
