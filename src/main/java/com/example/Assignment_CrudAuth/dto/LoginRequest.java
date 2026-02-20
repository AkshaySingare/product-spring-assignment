package com.example.Assignment_CrudAuth.dto;

public record LoginRequest(
        String username,
        String password
) {}