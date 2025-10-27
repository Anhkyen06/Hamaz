package com.yourcompany.ecommerce.config;

import com.yourcompany.ecommerce.entity.User;
import com.yourcompany.ecommerce.entity.Product;
import com.yourcompany.ecommerce.entity.Category;
import com.yourcompany.ecommerce.repository.UserRepository;
import com.yourcompany.ecommerce.repository.ProductRepository;
import com.yourcompany.ecommerce.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Component
public class TestDataConfig implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        createTestUsers();
        createTestCategories();
        createTestProducts();
    }

    private void createTestUsers() {
        // Check if users already exist
        if (userRepository.findByUsername("admin").isPresent()) {
            return;
        }

        // Admin user
        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setEmail("admin@hamaz.vn");
        admin.setFirstName("Admin");
        admin.setLastName("User");
        admin.setRole("ADMIN");
        admin.setIsActive(true);
        admin.setIsEmailVerified(true);
        userRepository.save(admin);

        // Customer user
        User customer = new User();
        customer.setUsername("customer");
        customer.setPassword(passwordEncoder.encode("customer123"));
        customer.setEmail("customer@hamaz.vn");
        customer.setFirstName("Customer");
        customer.setLastName("User");
        customer.setRole("CUSTOMER");
        customer.setIsActive(true);
        customer.setIsEmailVerified(true);
        userRepository.save(customer);

        // Seller user
        User seller = new User();
        seller.setUsername("seller");
        seller.setPassword(passwordEncoder.encode("seller123"));
        seller.setEmail("seller@hamaz.vn");
        seller.setFirstName("Seller");
        seller.setLastName("User");
        seller.setRole("SELLER");
        seller.setIsActive(true);
        seller.setIsEmailVerified(true);
        userRepository.save(seller);

        // Test user
        User testUser = new User();
        testUser.setUsername("testuser");
        testUser.setPassword(passwordEncoder.encode("test123"));
        testUser.setEmail("test@hamaz.vn");
        testUser.setFirstName("Test");
        testUser.setLastName("User");
        testUser.setRole("CUSTOMER");
        testUser.setIsActive(true);
        testUser.setIsEmailVerified(true);
        userRepository.save(testUser);

        System.out.println("✅ Test users created successfully!");
    }

    private void createTestCategories() {
        if (categoryRepository.count() > 0) {
            return;
        }

        // Main categories
        Category electronics = new Category();
        electronics.setName("Điện tử");
        electronics.setDescription("Thiết bị điện tử và công nghệ");
        electronics.setIsActive(true);
        categoryRepository.save(electronics);

        Category fashion = new Category();
        fashion.setName("Thời trang");
        fashion.setDescription("Quần áo và phụ kiện thời trang");
        fashion.setIsActive(true);
        categoryRepository.save(fashion);

        Category home = new Category();
        home.setName("Gia dụng");
        home.setDescription("Đồ dùng gia đình và nội thất");
        home.setIsActive(true);
        categoryRepository.save(home);

        Category books = new Category();
        books.setName("Sách");
        books.setDescription("Sách và tài liệu");
        books.setIsActive(true);
        categoryRepository.save(books);

        System.out.println("✅ Test categories created successfully!");
    }

    private void createTestProducts() {
        if (productRepository.count() > 0) {
            return;
        }

        // Get categories
        Category electronics = categoryRepository.findByName("Điện tử").orElse(null);
        Category fashion = categoryRepository.findByName("Thời trang").orElse(null);

        if (electronics != null) {
            // iPhone 15 Pro Max
            Product iphone = new Product();
            iphone.setName("iPhone 15 Pro Max");
            iphone.setDescription("iPhone 15 Pro Max với chip A17 Pro, camera 48MP, màn hình 6.7 inch");
            iphone.setPrice(new BigDecimal("29990000"));
            iphone.setOriginalPrice(new BigDecimal("32990000"));
            iphone.setStock(50);
            iphone.setSku("IPHONE15PM");
            iphone.setBrand("Apple");
            iphone.setModel("iPhone 15 Pro Max");
            iphone.setColor("Titanium Natural");
            iphone.setSize("256GB");
            iphone.setImageUrls(Arrays.asList("/placeholder-product.jpg"));
            iphone.setCategory(electronics);
            iphone.setIsActive(true);
            iphone.setIsFeatured(true);
            iphone.setAverageRating(4.8);
            iphone.setReviewCount(1250);
            productRepository.save(iphone);

            // Samsung Galaxy S24 Ultra
            Product samsung = new Product();
            samsung.setName("Samsung Galaxy S24 Ultra");
            samsung.setDescription("Samsung Galaxy S24 Ultra với S Pen, camera 200MP, màn hình 6.8 inch");
            samsung.setPrice(new BigDecimal("24990000"));
            samsung.setOriginalPrice(new BigDecimal("27990000"));
            samsung.setStock(30);
            samsung.setSku("SAMSUNG24U");
            samsung.setBrand("Samsung");
            samsung.setModel("Galaxy S24 Ultra");
            samsung.setColor("Titanium Black");
            samsung.setSize("512GB");
            samsung.setImageUrls(Arrays.asList("/placeholder-product.jpg"));
            samsung.setCategory(electronics);
            samsung.setIsActive(true);
            samsung.setIsFeatured(true);
            samsung.setAverageRating(4.7);
            samsung.setReviewCount(980);
            productRepository.save(samsung);

            // MacBook Pro M3
            Product macbook = new Product();
            macbook.setName("MacBook Pro M3");
            macbook.setDescription("MacBook Pro 14 inch với chip M3, 16GB RAM, 512GB SSD");
            macbook.setPrice(new BigDecimal("45990000"));
            macbook.setOriginalPrice(new BigDecimal("49990000"));
            macbook.setStock(20);
            macbook.setSku("MACBOOKM3");
            macbook.setBrand("Apple");
            macbook.setModel("MacBook Pro M3");
            macbook.setColor("Space Gray");
            macbook.setSize("14 inch");
            macbook.setImageUrls(Arrays.asList("/placeholder-product.jpg"));
            macbook.setCategory(electronics);
            macbook.setIsActive(true);
            macbook.setIsFeatured(true);
            macbook.setAverageRating(4.9);
            macbook.setReviewCount(650);
            productRepository.save(macbook);

            // Dell XPS 13
            Product dell = new Product();
            dell.setName("Dell XPS 13");
            dell.setDescription("Dell XPS 13 với Intel Core i7, 16GB RAM, 512GB SSD");
            dell.setPrice(new BigDecimal("32990000"));
            dell.setOriginalPrice(new BigDecimal("35990000"));
            dell.setStock(25);
            dell.setSku("DELLXPS13");
            dell.setBrand("Dell");
            dell.setModel("XPS 13");
            dell.setColor("Platinum Silver");
            dell.setSize("13.4 inch");
            dell.setImageUrls(Arrays.asList("/placeholder-product.jpg"));
            dell.setCategory(electronics);
            dell.setIsActive(true);
            dell.setIsFeatured(false);
            dell.setAverageRating(4.6);
            dell.setReviewCount(420);
            productRepository.save(dell);
        }

        System.out.println("✅ Test products created successfully!");
    }
}










