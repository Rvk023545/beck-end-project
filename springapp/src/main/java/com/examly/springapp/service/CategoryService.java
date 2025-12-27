package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;

@Service
public class CategoryService {
    @Autowired
    CategoryRepo cr;

    public Category createC(Category c){
        return cr.save(c);
    }
    
    public List<Category> getAllC(){
        return cr.findAll();
    }
    
    public Category getcbyid(Long categoryId){
        return cr.findById(categoryId).orElse(null);
    }
    
    public Category updatdcbyid(long categoryId, Category newCat){
        if(!cr.existsById(categoryId)){
            return null;
        }
        Category existing = cr.findById(categoryId).orElse(null);
        if(existing != null){
            existing.setCategoryName(newCat.getCategoryName());
            return cr.save(existing);
        }
        return null;
    }
    
    public boolean deletecbyid(long categoryId){
        if(!cr.existsById(categoryId)){
            return false;
        }
        cr.deleteById(categoryId);
        return true;
    }
    
    public Page<Category> getPaginatedCategories(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return cr.findAll(pageable);
    }
}
