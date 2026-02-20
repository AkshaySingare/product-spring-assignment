package com.example.Assignment_CrudAuth.service;

import com.example.Assignment_CrudAuth.dto.ProductRequest;
import com.example.Assignment_CrudAuth.dto.ProductResponse;
import com.example.Assignment_CrudAuth.entity.Product;
import com.example.Assignment_CrudAuth.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    @Override
    public Page<ProductResponse> getAll(Pageable pageable){
        return repo.findAll(pageable)
                .map(p -> new ProductResponse(p.getId(),p.getProductName()));
    }

    @Override
    public ProductResponse getById(Integer id){
        Product p = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product Not found"));
        return new ProductResponse(p.getId(),p.getProductName());
    }

    @Override
    public ProductResponse create(ProductRequest req,String user){
        Product p=new Product();
        p.setProductName(req.productName());
        p.setCreatedBy(user);
        p.setCreatedOn(LocalDateTime.now());
        repo.save(p);
        return new ProductResponse(p.getId(),p.getProductName());
    }

    @Override
    public ProductResponse update(Integer id, ProductRequest req, String user){
//        Product p=repo.findById(id).orElseThrow();
        Product p = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        p.setProductName(req.productName());
        p.setModifiedBy(user);
        p.setModifiedOn(LocalDateTime.now());
        repo.save(p);
        return new ProductResponse(p.getId(),p.getProductName());
    }

    @Override
    public void delete(Integer id){
        Product p = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        repo.delete(p);
    }
}