package com.yourcompany.ecommerce.service;

import com.yourcompany.ecommerce.entity.ProductReview;
import com.yourcompany.ecommerce.entity.Product;
import com.yourcompany.ecommerce.entity.User;
import com.yourcompany.ecommerce.repository.ProductReviewRepository;
import com.yourcompany.ecommerce.repository.ProductRepository;
import com.yourcompany.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    @Autowired
    private ProductReviewRepository reviewRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private UserRepository userRepository;

    public Page<ProductReview> getProductReviews(Long productId, Pageable pageable) {
        return reviewRepository.findByProductIdOrderByCreatedAtDesc(productId, pageable);
    }

    public void createReview(ProductReview review, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Product product = productRepository.findById(review.getProduct().getId())
                .orElseThrow(() -> new RuntimeException("Product not found"));
        
        review.setUser(user);
        review.setProduct(product);
        
        ProductReview savedReview = reviewRepository.save(review);
        
        // Update product rating
        updateProductRating(product.getId());
    }

    public List<ProductReview> getUserReviews(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return reviewRepository.findByUserId(user.getId());
    }

    public void markAsHelpful(Long reviewId) {
        ProductReview review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));
        
        review.setHelpfulCount(review.getHelpfulCount() + 1);
        reviewRepository.save(review);
    }

    private void updateProductRating(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        
        List<ProductReview> reviews = reviewRepository.findByProductId(productId);
        
        if (!reviews.isEmpty()) {
            double averageRating = reviews.stream()
                    .mapToInt(ProductReview::getRating)
                    .average()
                    .orElse(0.0);
            
            product.setAverageRating(averageRating);
            product.setReviewCount(reviews.size());
            productRepository.save(product);
        }
    }
}

