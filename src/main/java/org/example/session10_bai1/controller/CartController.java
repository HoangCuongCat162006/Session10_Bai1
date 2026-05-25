package org.example.session10_bai1.controller;


import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.example.session10_bai1.dto.AddCartItemRequest;
import org.example.session10_bai1.entity.CartItem;
import org.example.session10_bai1.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Hàm thêm sản phẩm vào giỏ hàng
    @PostMapping("/add")
    public ResponseEntity<CartItem> addToCart(@Valid @RequestBody AddCartItemRequest request) {
        log.info("Controller nhận request add to cart");
        CartItem cartItem = cartService.addToCart(request);
        return ResponseEntity.ok(cartItem);
    }

    // Hàm lấy giỏ hàng theo userId
    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCart(@PathVariable String userId) {
        log.info("Controller nhận request get cart cho user: {}", userId);
        List<CartItem> cart = cartService.getCartByUserId(userId);
        return ResponseEntity.ok(cart);
    }
}
