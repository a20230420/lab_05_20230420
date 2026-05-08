package com.example.lab05_20230420.Repository;

import com.example.lab05_20230420.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
