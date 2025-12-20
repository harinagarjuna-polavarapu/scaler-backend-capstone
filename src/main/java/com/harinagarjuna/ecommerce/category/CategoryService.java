package com.harinagarjuna.ecommerce.category;

import com.harinagarjuna.ecommerce.category.dtos.CategoryRequestDTO;
import com.harinagarjuna.ecommerce.category.dtos.CategoryResponseDTO;

import java.util.List;

public interface CategoryService {
    Category createCategory(CategoryRequestDTO request);

    List<CategoryResponseDTO> getAllCategories();

    Category getCategoryById(Long id);

    Category updateCategory(Long id, CategoryRequestDTO request);

    void deleteCategory(Long id);
}
