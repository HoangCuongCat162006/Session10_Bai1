package org.example.session10_bai1.service;



import lombok.extern.slf4j.Slf4j;
import org.example.session10_bai1.dto.AddCartItemRequest;
import org.example.session10_bai1.entity.CartItem;
import org.example.session10_bai1.repository.CartItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class CartService {

    private final CartItemRepository cartItemRepository;

    public CartService(CartItemRepository cartItemRepository) {
        this.cartItemRepository = cartItemRepository;
    }

    // Hàm thêm sản phẩm vào giỏ hàng
    public CartItem addToCart(AddCartItemRequest request) {
        log.info("Nhận request thêm vào giỏ hàng: userId={}, productId={}, quantity={}",
                request.getUserId(), request.getProductId(), request.getQuantity());

        if (request.getQuantity() <= 0) {
            log.warn("Cảnh báo: User {} cố thêm quantity <= 0", request.getUserId());
            throw new IllegalArgumentException("Số lượng phải lớn hơn 0");
        }

        CartItem existingItem = cartItemRepository
                .findByUserIdAndProductId(request.getUserId(), request.getProductId())
                .orElse(null);

        if (existingItem != null) {
            int newQuantity = existingItem.getQuantity() + request.getQuantity();
            existingItem.setQuantity(newQuantity);
            CartItem saved = cartItemRepository.save(existingItem);
            log.info("Cập nhật số lượng thành công. userId={}, productId={}, newQuantity={}",
                    request.getUserId(), request.getProductId(), newQuantity);
            return saved;
        } else {
            CartItem newItem = new CartItem();
            newItem.setUserId(request.getUserId());
            newItem.setProductId(request.getProductId());
            newItem.setQuantity(request.getQuantity());

            CartItem saved = cartItemRepository.save(newItem);
            log.info("Thêm mới sản phẩm vào giỏ thành công. userId={}, productId={}, quantity={}",
                    request.getUserId(), request.getProductId(), request.getQuantity());
            return saved;
        }
    }

    // Hàm lấy giỏ hàng theo userId
    public List<CartItem> getCartByUserId(String userId) {
        log.info("Lấy giỏ hàng của user: {}", userId);
        return cartItemRepository.findByUserId(userId);
    }
}
