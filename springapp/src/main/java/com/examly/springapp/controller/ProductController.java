package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    ProductService ps;

    @PostMapping
    public ResponseEntity<?> createC(@RequestBody Product p){
        Product savedP = ps.createP(p);
        if(savedP != null){
            return new ResponseEntity<>(savedP, HttpStatus.CREATED);
        }
        return new ResponseEntity<>("Bad Request", HttpStatus.BAD_REQUEST);
    } 
    
    @GetMapping
    public ResponseEntity<List<Product>> getAllP(){
        List<Product> products = ps.getAllP();
        if(products != null && !products.isEmpty()){
            return new ResponseEntity<>(products, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getcbyid(@PathVariable long id){
        Product product = ps.getcbyid(id);
        if(product != null){
            return new ResponseEntity<>(product, HttpStatus.OK);
        }
        return new ResponseEntity<>("Product not found", HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updatecbyid(@PathVariable long id, @RequestBody Product p){
        Product updated = ps.updatdcbyid(id, p);
        if(updated != null){
            return new ResponseEntity<>(updated, HttpStatus.OK);
        }
        return new ResponseEntity<>("Product not found", HttpStatus.NOT_FOUND);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        boolean deleted = ps.deletepbyid(id);
        if (deleted) {
            return new ResponseEntity<>("Deleted successfully", HttpStatus.OK);
        }
        return new ResponseEntity<>("Product not found", HttpStatus.NOT_FOUND);
    }
    
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Product>> getPaginatedProduct(
            @PathVariable int page,
            @PathVariable int size) {
        Page<Product> products = ps.getPaginatedProduct(page, size);
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    @GetMapping("/category/{categoryName}")
    public ResponseEntity<List<Product>> getByCategory(
            @PathVariable String categoryName) {
        List<Product> products = ps.getProductsByCategory(categoryName);
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    @GetMapping("/name/{productName}")
    public ResponseEntity<?> getByName(
            @PathVariable String productName) {
        List<Product> products = ps.getProductsByName(productName);
        if (products.isEmpty()) {
            return new ResponseEntity<>("No products found with name: " + productName, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(products, HttpStatus.OK);
    }
}
