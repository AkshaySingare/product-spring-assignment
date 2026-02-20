package com.example.Assignment_CrudAuth.repository;

import com.example.Assignment_CrudAuth.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Integer> {}
