package com.example.catalog_service.repository;

import com.example.catalog_service.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrdeRepository extends JpaRepository<Orders, Integer> {
    List<Orders> findByCategory(String category);
}
