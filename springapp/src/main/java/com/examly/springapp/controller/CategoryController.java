package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Category;
import com.examly.springapp.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @Autowired
    CategoryService cs;

    @PostMapping
    public ResponseEntity<?> createC(@RequestBody Category c){
        if(c.getCategoryName() == null || c.getCategoryName().trim().isEmpty()) {
            return new ResponseEntity<>("Category name cannot be empty", HttpStatus.BAD_REQUEST);
        }
        Category savedC = cs.createC(c);
        if(savedC != null){
            return new ResponseEntity<>(savedC, HttpStatus.CREATED);
        }
        return new ResponseEntity<>("Bad Request", HttpStatus.BAD_REQUEST);
    } 
    
    @GetMapping
    public ResponseEntity<List<Category>> getAllC(){
        List<Category> categories = cs.getAllC();
        if(categories.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getcbyid(@PathVariable long id){
        Category category = cs.getcbyid(id);
        if(category != null){
            return new ResponseEntity<>(category, HttpStatus.OK);
        }
        return new ResponseEntity<>("Category not found", HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updatecbyid(@PathVariable long id, @RequestBody Category c){
        Category updated = cs.updatdcbyid(id, c);
        if(updated != null){
            return new ResponseEntity<>(updated, HttpStatus.OK);
        }
        return new ResponseEntity<>("Category not found", HttpStatus.NOT_FOUND);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long id) {
        boolean deleted = cs.deletecbyid(id);
        if (deleted) {
            return new ResponseEntity<>("Deleted successfully", HttpStatus.OK);
        }
        return new ResponseEntity<>("Category not found", HttpStatus.NOT_FOUND);
    }
    
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Category>> getPaginatedCategories(
            @PathVariable int page,
            @PathVariable int size) {
        Page<Category> categories = cs.getPaginatedCategories(page, size);
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }
}
