package com.secondhand;

import com.secondhand.model.User;
import com.secondhand.model.Product;
import com.secondhand.service.UserService;
import com.secondhand.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class TestData implements CommandLineRunner {
    @Autowired
    private UserService userService;

    @Autowired
    private ProductService productService;

    @Override
    public void run(String... args) throws Exception {
        // 创建测试用户
        User user1 = new User();
        user1.setUsername("user1");
        user1.setPassword("password1");
        user1.setEmail("user1@example.com");
        userService.save(user1);

        User user2 = new User();
        user2.setUsername("user2");
        user2.setPassword("password2");
        user2.setEmail("user2@example.com");
        userService.save(user2);

        // 创建测试商品
        Product product1 = new Product();
        product1.setName("iPhone 12");
        product1.setDescription("9成新，无划痕");
        product1.setPrice(new BigDecimal(3999));
        product1.setImageUrl("https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=iPhone%2012%20smartphone&image_size=square");
        product1.setUser(user1);
        productService.save(product1);

        Product product2 = new Product();
        product2.setName("MacBook Pro");
        product2.setDescription("2020款，13英寸");
        product2.setPrice(new BigDecimal(6999));
        product2.setImageUrl("https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=MacBook%20Pro%20laptop&image_size=square");
        product2.setUser(user2);
        productService.save(product2);

        System.out.println("测试数据初始化完成");
    }
}