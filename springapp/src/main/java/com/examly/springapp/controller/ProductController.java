package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Product;
import com.examly.springapp.service.ProductServiceImpl;

@RequestMapping("/api/products")
@RestController
public class ProductController {
    @Autowired
    ProductServiceImpl service;
    @PostMapping("")
    public ResponseEntity<Product> addProduct(@RequestBody Product product)
    {
        Product p=service.storeProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(p);
    }
    @GetMapping("")
    public ResponseEntity<List<Product>> getProducts()
    {
        List<Product> p=service.getAllProducts();
        return ResponseEntity.status(HttpStatus.OK).body(p);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductId(@PathVariable Long id)
    {
        Product p=service.getProductById(id);
        return ResponseEntity.status(HttpStatus.OK).body(p);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProductId(@PathVariable Long id,@RequestBody Product product)
    {
        Product p=service.updateProductById(id, product);
        return ResponseEntity.status(HttpStatus.OK).body(p);
    }
    @GetMapping("/category/{categoryName}")
    public ResponseEntity<List<Product>> getProductCategoryName(@PathVariable String categoryName)
    {
        List<Product> p=service.getProductByCategoryName(categoryName);
        return ResponseEntity.status(HttpStatus.OK).body(p);
    }
    @GetMapping("/name/{productName}")
    public ResponseEntity<?> getProductName(@PathVariable String productName)
    {
        List<Product> p=service.getProductByName(productName);
        if(!p.isEmpty())
        {
        return ResponseEntity.status(HttpStatus.OK).body(p);
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No products found with name: "+productName);
        }
    }
}
