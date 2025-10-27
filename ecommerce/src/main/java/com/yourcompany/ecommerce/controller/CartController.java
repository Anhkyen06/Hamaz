package com.yourcompany.ecommerce.controller;

import com.yourcompany.ecommerce.dto.CartItemDto;
import com.yourcompany.ecommerce.dto.CartViewDto;
import com.yourcompany.ecommerce.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<Void> addToCart(@RequestBody CartItemDto cartItemDto, Principal principal) {
        cartService.addToCart(principal.getName(), cartItemDto);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<CartViewDto> getCart(Principal principal) {
        CartViewDto cart = cartService.getCart(principal.getName());
        return ResponseEntity.ok(cart);
    }

    @DeleteMapping
    public ResponseEntity<Void> clearCart(Principal principal) {
        cartService.clearCart(principal.getName());
        return ResponseEntity.ok().build();
    }
}