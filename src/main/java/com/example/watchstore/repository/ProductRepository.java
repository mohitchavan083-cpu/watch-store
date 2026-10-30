package com.example.watchstore.repository;

import com.example.watchstore.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByActiveTrueOrderByIdDesc();
    List<Product> findTop8ByFeaturedTrueAndActiveTrueOrderByIdDesc();
    List<Product> findByCategoryIgnoreCaseAndActiveTrueOrderByIdDesc(String category);
    List<Product> findByBrandIgnoreCaseAndActiveTrueOrderByIdDesc(String brand);
    List<Product> findByNameContainingIgnoreCaseOrBrandContainingIgnoreCaseAndActiveTrueOrderByIdDesc(String name, String brand);
}
