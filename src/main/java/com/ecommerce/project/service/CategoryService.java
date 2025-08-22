package com.ecommerce.project.service;
import java.util.*;
import com.ecommerce.project.model.Category;

public interface CategoryService {
    public List<Category> getAllCategories();
    void createCategory(Category category);
    public String deleteCategory(int categoryId);
    public Category updateCategory(Category category, int categoryId);

}
