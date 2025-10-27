package com.yourcompany.ecommerce.service;

import com.yourcompany.ecommerce.dto.CartItemDto;
import com.yourcompany.ecommerce.dto.CartViewDto;
import com.yourcompany.ecommerce.entity.Product;
import com.yourcompany.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CartService {

    // Key: username, Value: Map<productId, quantity>
    private final Map<String, Map<Long, Integer>> userCarts = new ConcurrentHashMap<>();

    @Autowired
    private ProductRepository productRepository;

    public void addToCart(String username, CartItemDto cartItemDto) {
        userCarts.computeIfAbsent(username, k -> new ConcurrentHashMap<>())
                .merge(cartItemDto.getProductId(), cartItemDto.getQuantity(), Integer::sum);
    }

    public CartViewDto getCart(String username) {
        Map<Long, Integer> cart = userCarts.getOrDefault(username, new ConcurrentHashMap<>());
        if (cart.isEmpty()) {
            return CartViewDto.builder()
                    .items(new ArrayList<>())
                    .totalPrice(BigDecimal.ZERO)
                    .build();
        }

        List<Long> productIds = new ArrayList<>(cart.keySet());
        List<Product> products = productRepository.findAllById(productIds);

        List<CartViewDto.CartItemDetail> itemDetails = new ArrayList<>();
        for (Product product : products) {
            if (product == null || product.getId() == null || product.getPrice() == null || product.getName() == null) {
                continue;
            }
            int quantity = cart.getOrDefault(product.getId(), 0);
            if (quantity <= 0) {
                continue;
            }
            BigDecimal price = product.getPrice();
            BigDecimal subtotal = price.multiply(BigDecimal.valueOf(quantity));

            CartViewDto.CartItemDetail detail = CartViewDto.CartItemDetail.builder()
                    .productId(product.getId())
                    .productName(product.getName())
                    .quantity(quantity)
                    .price(price)
                    .subtotal(subtotal)
                    .build();

            itemDetails.add(detail);
        }

        BigDecimal totalPrice = itemDetails.stream()
                .map(CartViewDto.CartItemDetail::getSubtotal)
                .filter(sub -> sub != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return CartViewDto.builder()
                .items(itemDetails)
                .totalPrice(totalPrice)
                .build();
    }

    public void clearCart(String username) {
        userCarts.remove(username);
    }

    public Map<Long, Integer> getUserCartItems(String username) {
        return userCarts.getOrDefault(username, new ConcurrentHashMap<>());
    }
}