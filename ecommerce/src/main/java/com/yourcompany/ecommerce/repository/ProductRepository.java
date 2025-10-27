package com.yourcompany.ecommerce.repository;

import com.yourcompany.ecommerce.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {
    List<Product> findByIsFeaturedTrueAndIsActiveTrue();
    List<Product> findByIsActiveTrue();
    Page<Product> findByCategoryIdAndIsActiveTrue(Long categoryId, Pageable pageable);
    List<Product> findByBrandAndIsActiveTrue(String brand);
    List<Product> findByNameContainingIgnoreCaseAndIsActiveTrue(String name);
    List<Product> findByPriceBetweenAndIsActiveTrue(Double minPrice, Double maxPrice);
}