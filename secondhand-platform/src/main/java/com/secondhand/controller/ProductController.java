package com.secondhand.controller;

import com.secondhand.model.Product;
import com.secondhand.model.User;
import com.secondhand.service.ProductService;
import com.secondhand.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductService productService;
    @Autowired
    private UserService userService;

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.findAll();
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        if (product.getUserId() != null) {
            User user = userService.findById(product.getUserId());
            if (user != null) {
                product.setUser(user);
            }
        }
        return productService.save(product);
    }
}