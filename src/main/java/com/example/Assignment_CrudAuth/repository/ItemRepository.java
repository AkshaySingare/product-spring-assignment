package com.example.Assignment_CrudAuth.repository;

import com.example.Assignment_CrudAuth.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item,Integer> {}