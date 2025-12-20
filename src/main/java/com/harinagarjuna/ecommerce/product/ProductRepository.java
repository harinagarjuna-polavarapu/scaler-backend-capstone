package com.harinagarjuna.ecommerce.product;

import com.harinagarjuna.ecommerce.category.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategory(Category category);
}
