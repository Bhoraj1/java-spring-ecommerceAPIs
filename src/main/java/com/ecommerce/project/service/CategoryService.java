package com.ecommerce.project.service;

import com.ecommerce.project.modal.Category;

import java.util.List;

public interface CategoryService {
    List<Category> getAllCategores();

    void createCategory(Category category);

    String deleteCategory(Long categoryId);

    Category updateCategory(Category category, Long categoryId);
}
