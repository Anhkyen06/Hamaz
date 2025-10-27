package com.yourcompany.ecommerce.controller;

import com.yourcompany.ecommerce.entity.ProductReview;
import com.yourcompany.ecommerce.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @GetMapping("/product/{productId}")
    public Page<ProductReview> getProductReviews(
            @PathVariable Long productId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return reviewService.getProductReviews(productId, pageable);
    }

    @PostMapping
    public ResponseEntity<?> createReview(@RequestBody ProductReview review, Principal principal) {
        try {
            reviewService.createReview(review, principal.getName());
            return ResponseEntity.ok("Review created successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/user")
    public List<ProductReview> getUserReviews(Principal principal) {
        return reviewService.getUserReviews(principal.getName());
    }

    @PutMapping("/{reviewId}/helpful")
    public ResponseEntity<?> markAsHelpful(@PathVariable Long reviewId) {
        try {
            reviewService.markAsHelpful(reviewId);
            return ResponseEntity.ok("Review marked as helpful");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}

