package com.ecommerce.project.controller;

import java.util.*;
import com.ecommerce.project.model.Category;
import com.ecommerce.project.service.CategoryService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController

// @RequestMapping("/api") - it will take common for whole class no need to specify in each map.

public class CategoryController {
    public CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }


    // in these mapping we can also return string ,but it doesn't show error when any category is not present.
    @RequestMapping( value = "api/public/categories",method =RequestMethod.GET)
    //@GetMapping("/api/public/categories")
    public ResponseEntity<List<Category>> getAllCategories(){
        List<Category>  categories =categoryService.getAllCategories();
        return new ResponseEntity<>(categories,HttpStatus.OK);
    }

    @PostMapping("/api/public/categories")
    // use post man to get body.
    public ResponseEntity<String> createCategory(@RequestBody Category category){
        categoryService.createCategory(category);

        return new ResponseEntity<>("Category added successfully",HttpStatus.OK);
    }

    @DeleteMapping("/api/admin/categories/{categoryId}")
    public ResponseEntity<String> deleteCategory(@PathVariable int categoryId){
        try {
            String hu = categoryService.deleteCategory(categoryId);
            //return ResponseEntity.ok(hu);
            return ResponseEntity.status(HttpStatus.OK).body(hu);
            //return new ResponseEntity<>(hu, HttpStatus.OK);
        }
        catch (ResponseStatusException e){
            return new ResponseEntity<>(e.getReason(),e.getStatusCode());
        }
    }

    @PutMapping("/api/public/categories/{categoryId}")
    public ResponseEntity<String> updateCategory(@RequestBody Category category,@PathVariable int categoryId){
        try {
            Category savedCategory = categoryService.updateCategory(category,categoryId);
            return new ResponseEntity<>("Category with categoryId" +categoryId+" Updated",HttpStatus.OK);
        }
        catch (ResponseStatusException e){
            return new ResponseEntity<>(e.getReason(),e.getStatusCode());
        }
    }


}
