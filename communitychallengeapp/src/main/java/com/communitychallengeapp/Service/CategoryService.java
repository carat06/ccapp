package com.communitychallengeapp.Service;

import com.communitychallengeapp.Entity.Category;

import java.util.List;
import com.communitychallengeapp.Repository.CategoryRepository;
import org.springframework.stereotype.Service;


@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category createCategory(Category category) {
        return categoryRepository.save(category);
    }

    public Category getCategoryById(int id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }


    public Category updateCategory(int id, Category categoryDetails) {
        Category category = getCategoryById(id);

        category.setCategoryName(categoryDetails.getCategoryName());

        return categoryRepository.save(category);
    }

    public void deleteCategory(int id) {
        categoryRepository.deleteById(id);
    }
}