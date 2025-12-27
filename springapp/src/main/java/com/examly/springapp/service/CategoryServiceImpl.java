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
public class CategoryServiceImpl {
    @Autowired
    CategoryRepo repo;
    public Category storeCategory(Category category)
    {
        repo.save(category);
        return category;
    }
    public List<Category> getAllCategories()
    {
        return repo.findAll();
    }
    public Category getCategoryById(Long categoryId)
    {
        return repo.findById(categoryId).get();
    }
    public Category updateCategoryById(Long categoryId,Category category)
    {
        Category c=repo.findById(categoryId).get();
        c.setCategoryName(category.getCategoryName());
        return repo.save(c);
    }
    public Page<Category> getCategoryWithPage(int pageNumber,int pageSize)
    {
        Pageable pageable=PageRequest.of(pageNumber, pageSize);
        return repo.findAll(pageable);
    }
}
