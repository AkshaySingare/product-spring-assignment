package com.example.Assignment_CrudAuth.service;

import com.example.Assignment_CrudAuth.dto.ProductRequest;
import com.example.Assignment_CrudAuth.dto.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductService {
    Page<ProductResponse> getAll(Pageable pageable);
    ProductResponse getById(Integer id);
    ProductResponse create(ProductRequest request, String user);
    ProductResponse update(Integer id,ProductRequest request,String user);
    void delete(Integer id);
}