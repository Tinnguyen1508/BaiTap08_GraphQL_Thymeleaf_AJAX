package com.example.demo.controller;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.example.demo.entity.Category;
import com.example.demo.entity.Product;
import com.example.demo.model.CategoryInput;
import com.example.demo.model.ProductInput;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;

@Controller
public class GraphQLApiController {

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private CategoryRepository categoryRepo;

    // ================== CATEGORY ==================
    @QueryMapping
    public List<Category> categories() {
        return categoryRepo.findAll();
    }

    @QueryMapping
    public Optional<Category> categoryById(@Argument Integer id) {
        return categoryRepo.findById(id);
    }

    @QueryMapping
    public Page<Category> searchCategories(@Argument String name, @Argument int page, @Argument int size) {
        String kw = (name == null) ? "" : name;
        return categoryRepo.findByNameContainingIgnoreCase(kw, PageRequest.of(page, size));
    }

    @MutationMapping
    public Category createCategory(@Argument CategoryInput category) {
        Category c = new Category();
        c.setName(category.getName());
        c.setImages(category.getImages());
        c.setStatus(category.getStatus() != null ? category.getStatus() : 1);
        return categoryRepo.save(c);
    }

    @MutationMapping
    public Category updateCategory(@Argument Integer id, @Argument CategoryInput category) {
        Category c = categoryRepo.findById(id).orElseThrow();
        c.setName(category.getName());
        c.setImages(category.getImages());
        if (category.getStatus() != null) {
            c.setStatus(category.getStatus());
        }
        return categoryRepo.save(c);
    }

    @MutationMapping
    public Boolean deleteCategoryById(@Argument Integer id) {
        categoryRepo.deleteById(id);
        return true;
    }

    // ================== PRODUCT ==================
    @QueryMapping
    public List<Product> productsSortedByPriceAsc() {
        return productRepo.findAllByOrderByUnitPriceAsc();
    }

    @QueryMapping
    public List<Product> productsByCategoryId(@Argument Integer categoryId) {
        return productRepo.findByCategoryId(categoryId);
    }

    @QueryMapping
    public Page<Product> searchProducts(@Argument String productName, @Argument int page, @Argument int size) {
        String kw = (productName == null) ? "" : productName;
        return productRepo.findByProductNameContainingIgnoreCase(kw, PageRequest.of(page, size));
    }

    @QueryMapping
    public Optional<Product> productById(@Argument Long productId) {
        return productRepo.findById(productId);
    }

    @MutationMapping
    public Product createProduct(@Argument ProductInput product) {
        Category cat = categoryRepo.findById(product.getCategoryId()).orElseThrow();
        Product p = new Product();
        p.setProductName(product.getProductName());
        p.setQuantity(product.getQuantity());
        p.setUnitPrice(product.getUnitPrice());
        p.setImages(product.getImages());
        p.setDescription(product.getDescription());
        p.setDiscount(product.getDiscount());
        p.setStatus(product.getStatus());
        p.setCreateDate(new Date());
        p.setCategory(cat);
        return productRepo.save(p);
    }

    @MutationMapping
    public Product updateProduct(@Argument Long productId, @Argument ProductInput product) {
        Product p = productRepo.findById(productId).orElseThrow();
        Category cat = categoryRepo.findById(product.getCategoryId()).orElseThrow();
        p.setProductName(product.getProductName());
        p.setQuantity(product.getQuantity());
        p.setUnitPrice(product.getUnitPrice());
        p.setImages(product.getImages());
        p.setDescription(product.getDescription());
        p.setDiscount(product.getDiscount());
        p.setStatus(product.getStatus());
        p.setCategory(cat);
        return productRepo.save(p);
    }

    @MutationMapping
    public Boolean deleteProductById(@Argument Long productId) {
        productRepo.deleteById(productId);
        return true;
    }
}