package com.ecommerce.project.service;

import com.ecommerce.project.model.Category;
import com.ecommerce.project.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService{

    int count=1;

    @Autowired
    public CategoryRepository categoryRepository;


    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public void createCategory(Category category) {
        category.setCategoryId(count++);
        //we use this to assign unique id
        categoryRepository.save(category);
    }

    @Override
    public String deleteCategory(int categoryId) {
        Category category1=categoryRepository.findById(categoryId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Response not found"));
        categoryRepository.delete(category1);
        return "CategoryId "+categoryId+" is successfully deleted";
    }


//    public String deleteCategory(int categoryId) {
//        List<Category> categories =categoryRepository.findAll();
//        Category category =categories.stream().filter(c->c.getCategoryId()==(categoryId)).findFirst().
//                orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Resource not found"));
//        categoryRepository.delete(category);
//        return "CategoryId "+categoryId+" is successfully deleted";
//    }

    @Override
    public Category updateCategory(Category category, int  categoryId) {
        Category savedcategory =categoryRepository.findById(categoryId)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Resource not found"));
        savedcategory.setCategoryId(categoryId);
        savedcategory = categoryRepository.save(category);
        return savedcategory;
    }


//    public Category updateCategory(Category category, int  categoryId) {
//        List<Category> categories=categoryRepository.findAll();
//        Optional<Category> optionalCategory = categories.stream()
//                .filter(c -> c.getCategoryId() == (categoryId))
//                .findFirst();
//        if (optionalCategory.isPresent()) {
//            Category existingCategory = optionalCategory.get();
//            existingCategory.setCategoryName(category.getCategoryName());
//            return categoryRepository.save(existingCategory);
//        } else {
//            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Resource not found");
//        }
//    }


}
