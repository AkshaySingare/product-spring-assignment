package com.example.Assignment_CrudAuth.controller;

import com.example.Assignment_CrudAuth.dto.ProductRequest;
import com.example.Assignment_CrudAuth.dto.ProductResponse;
import com.example.Assignment_CrudAuth.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
    @RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping
    public Page<ProductResponse> all(Pageable pageable){
        return service.getAll(pageable);
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/{id}")
    public ProductResponse one(@PathVariable Integer id){
        return service.getById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ProductResponse create(@Valid @RequestBody ProductRequest req,
                                  Authentication auth){
        return service.create(req,auth.getName());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable Integer id,
                                  @Valid @RequestBody ProductRequest req,
                                  Authentication auth){
        return service.update(id,req,auth.getName());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        service.delete(id);
    }
}
