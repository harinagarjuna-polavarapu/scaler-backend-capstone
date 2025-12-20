package com.harinagarjuna.ecommerce.category;


import com.harinagarjuna.ecommerce.category.dtos.CategoryRequestDTO;
import com.harinagarjuna.ecommerce.category.dtos.CategoryResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    @Override
    public Category createCategory(CategoryRequestDTO request) {
        Category category = new Category();
        category.setTitle(request.getTitle());
        return this.categoryRepository.save(category);
    }

    public CategoryResponseDTO map(Category category){
        CategoryResponseDTO dto = new CategoryResponseDTO();
        dto.setId(category.getId());
        dto.setTitle(category.getTitle());
        dto.setCreatedAt(category.getCreatedAt());
        return dto;
    }

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        return this.categoryRepository.findAll().stream().map(this::map).toList();
    }

    @Override
    public Category getCategoryById(Long id) {
        return this.categoryRepository.findById(id).orElseThrow(()-> new RuntimeException("Category not found"));
    }

    @Override
    public Category updateCategory(Long id, CategoryRequestDTO request) {
        Category category = this.getCategoryById(id);
        category.setTitle(request.getTitle());
        return this.categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(Long id) {
        this.categoryRepository.deleteById(id);
    }
}
