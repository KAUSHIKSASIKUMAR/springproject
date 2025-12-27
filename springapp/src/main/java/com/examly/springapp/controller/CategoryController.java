package com.examly.springapp.controller;

import java.util.List;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Category;
import com.examly.springapp.service.CategoryServiceImpl;

@RequestMapping("/api/categories")
@RestController
public class CategoryController {
    @Autowired
    CategoryServiceImpl service;
    @PostMapping("")
    public ResponseEntity<Category> addCategories(@RequestBody Category category)
    {
        try{
            Category c=service.storeCategory(category);
            return ResponseEntity.status(HttpStatus.CREATED).body(c);
        }catch(Exception obj)
        {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    @GetMapping("")
    public ResponseEntity<List<Category>> getCategories()
    {
            List<Category> c=service.getAllCategories();
            if(!c.isEmpty()){
            return ResponseEntity.status(HttpStatus.OK).body(c);
        }else
        {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
    }
    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryId(@PathVariable Long id)
    {
        try{
            Category c=service.getCategoryById(id);
            return ResponseEntity.status(HttpStatus.OK).body(c);
        }catch(Exception obj)
        {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategories(@PathVariable Long id,@RequestBody Category category)
    {
        Category c=service.updateCategoryById(id,category);
        return ResponseEntity.status(HttpStatus.OK).body(c);
    }
    @GetMapping("/page/{pageNumber}/{pageSize}")
    public ResponseEntity<Page<Category>> getCategoryPage(@PathVariable int pageNumber,@PathVariable int pageSize)
    {
        try{
            Page<Category> p=service.getCategoryWithPage(pageNumber,pageSize);
            return ResponseEntity.status(HttpStatus.OK).body(p);
        }catch(Exception obj)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @DeleteMapping("/api/categories/{id}")
    public Boolean deleteCategories(@PathVariable int id)
    {
        return null;
    }
}
