package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.CategoryRepo;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl {
    @Autowired
    ProductRepo productrepo;
    @Autowired
    CategoryRepo categoryrepo;
    public Product storeProduct(Product product)
    {
        Category c=categoryrepo.findById(product.getCategory().getCategoryId()).get();
        product.setCategory(c);
        productrepo.save(product);
        return product;
    }
    public List<Product> getAllProducts()
    {
        return productrepo.findAll();
    }
    public Product getProductById(Long id)
    {
        return productrepo.findById(id).get();
    }
    public Product updateProductById(Long id,Product product)
    {
        product.setProductId(id);
        return productrepo.save(product);
    }
    public List<Product> getProductByCategoryName(String categoryName)
    {
        return productrepo.findByCategory_CategoryName(categoryName);
    }
    public List<Product> getProductByName(String productName)
    {
        return productrepo.findByProductName(productName);
       }
}
