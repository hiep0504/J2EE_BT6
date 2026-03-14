package com.example.demo.config;

import com.example.demo.model.Category;
import com.example.demo.model.Product;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public DataLoader(CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {
        if (categoryRepository.count() == 0) {
            Category laptop = new Category();
            laptop.setName("Laptop");
            laptop = categoryRepository.save(laptop);
            Category phone = new Category();
            phone.setName("Điện thoại");
            phone = categoryRepository.save(phone);

            Product p1 = new Product();
            p1.setName("Lenovo ThinkPad T15 15.6\" Laptop Intel Core i7-10610U 512GB SSD 16GB RAM FHD");
            p1.setPrice(27000L);
            p1.setImage("https://images.unsplash.com/photo-1593642632559-0c6d3fc62b89?w=150");
            p1.setCategory(laptop);
            productRepository.save(p1);

            Product p2 = new Product();
            p2.setName("iPhone 16 Pro Max 1TB");
            p2.setPrice(41990L);
            p2.setImage("https://images.unsplash.com/photo-1695048133142-1a20484d2569?w=150");
            p2.setCategory(phone);
            productRepository.save(p2);
        }
    }
}
