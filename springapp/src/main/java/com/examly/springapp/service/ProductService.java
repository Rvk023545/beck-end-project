package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductService {
    @Autowired
    ProductRepo pr;

    public Product createP(Product p){
        return pr.save(p);
    }
    
    public List<Product> getAllP(){
        return pr.findAll();
    }
    
    public Product getcbyid(Long productId){
        return pr.findById(productId).orElse(null);
    }
    
    public Product updatdcbyid(long productId, Product newProd){
        if(!pr.existsById(productId)){
            return null;
        }
        Product existing = pr.findById(productId).orElse(null);
        if(existing != null){
            existing.setProductName(newProd.getProductName());
            existing.setPrice(newProd.getPrice());
            existing.setCategory(newProd.getCategory());
            return pr.save(existing);
        }
        return null;
    }
    
    public boolean deletepbyid(long productId){
        if(!pr.existsById(productId)){
            return false;
        }
        pr.deleteById(productId);
        return true;
    }
    
    public Page<Product> getPaginatedProduct(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return pr.findAll(pageable);
    }

    public List<Product> getProductsByCategory(String categoryName) {
        return pr.findByCategoryCategoryName(categoryName);
    }

    public List<Product> getProductsByName(String productName) {
        return pr.findByProductName(productName);
    }
}
