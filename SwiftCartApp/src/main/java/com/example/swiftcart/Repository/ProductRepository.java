package com.example.swiftcart.Repository;

import com.example.swiftcart.Entity.Product;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    Optional<Product> findBySku(String sku);
    
    boolean existsBySku(String sku);
    
    List<Product> findByIsAvailableTrue();
    
    List<Product> findByCategoryIgnoreCase(String category);
    
    List<Product> findByPriceBetween(double min, double max);
    
    @Query("SELECT p FROM Product p WHERE p.stockQuantity <= ?1")
    List<Product> findLowStockProducts(Integer threshold);
    
    @Query("SELECT p FROM Product p WHERE p.name LIKE %?1% OR p.description LIKE %?1%")
    Page<Product> searchProducts(String keyword, Pageable pageable);
}