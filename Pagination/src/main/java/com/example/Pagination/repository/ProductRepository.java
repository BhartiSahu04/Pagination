package com.example.Pagination.repository;

import com.example.Pagination.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    // Search products by name
    List<Product> findByNameContainingIgnoreCase(String name);

    @Query("SELECT p FROM Product p WHERE " +
            "(:name IS NULL OR p.name LIKE %:name%) AND " +
            "(p.price BETWEEN :minPrice AND :maxPrice) AND " +
            "(p.quantity BETWEEN :minQty AND :maxQty)")
    List<Product> filterProducts(String name,
                                 double minPrice,
                                 double maxPrice,
                                 int minQty,
                                 int maxQty);


}
