package com.example.Assignment_CrudAuth.dto;

public record RegisterRequest(
        String username,
        String password,
        String role
) {}