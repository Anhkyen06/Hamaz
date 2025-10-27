package com.yourcompany.ecommerce.service;

import com.yourcompany.ecommerce.entity.WishlistItem;
import com.yourcompany.ecommerce.entity.Product;
import com.yourcompany.ecommerce.entity.User;
import com.yourcompany.ecommerce.repository.WishlistItemRepository;
import com.yourcompany.ecommerce.repository.ProductRepository;
import com.yourcompany.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WishlistService {

    @Autowired
    private WishlistItemRepository wishlistRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private UserRepository userRepository;

    public List<WishlistItem> getUserWishlist(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return wishlistRepository.findByUserId(user.getId());
    }

    public void addToWishlist(String username, Long productId) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        
        Optional<WishlistItem> existingItem = wishlistRepository.findByUserIdAndProductId(user.getId(), productId);
        if (existingItem.isPresent()) {
            throw new RuntimeException("Product already in wishlist");
        }
        
        WishlistItem wishlistItem = new WishlistItem();
        wishlistItem.setUser(user);
        wishlistItem.setProduct(product);
        wishlistRepository.save(wishlistItem);
    }

    public void removeFromWishlist(String username, Long productId) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        wishlistRepository.deleteByUserIdAndProductId(user.getId(), productId);
    }

    public boolean isInWishlist(String username, Long productId) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        return wishlistRepository.findByUserIdAndProductId(user.getId(), productId).isPresent();
    }
}


