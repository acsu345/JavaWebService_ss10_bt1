package org.example.ss10_bt1.service;

import lombok.extern.slf4j.Slf4j;
import org.example.ss10_bt1.dto.CartItemDTO;
import org.example.ss10_bt1.entity.CartItem;
import org.example.ss10_bt1.repository.CartItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class CartItemService {
    @Autowired
    private CartItemRepository cartItemRepository;

    public ResponseEntity<?> addCartItem(CartItemDTO cartItemDTO) {
        log.info("Request to add product to cart: UserID={}, ProductID={}, Quantity={}",
                cartItemDTO.getUserId(), cartItemDTO.getProductId(), cartItemDTO.getQuantity());

        try {
            CartItem cartItem = cartItemRepository
                    .findByUserIdAndProductId(cartItemDTO.getUserId(), cartItemDTO.getProductId()).orElse(null);

            if (cartItem == null) {
                cartItem = new CartItem();
                cartItem.setUserId(cartItemDTO.getUserId());
                cartItem.setProductId(cartItemDTO.getProductId());
                cartItem.setQuantity(cartItemDTO.getQuantity());
                log.info("Creating new cart item for UserID={} and ProductID={}", cartItemDTO.getUserId(), cartItemDTO.getProductId());
            } else {
                int oldQuantity = cartItem.getQuantity();
                cartItem.setQuantity(oldQuantity + cartItemDTO.getQuantity());
                log.info("Updating existing cart item: UserID={}, ProductID={}, OldQuantity={}, NewQuantity={}",
                        cartItemDTO.getUserId(), cartItemDTO.getProductId(), oldQuantity, cartItem.getQuantity());
            }

            CartItem savedItem = cartItemRepository.save(cartItem);
            log.info("Successfully saved cart item: ID={}", savedItem.getId());
            return new ResponseEntity<>(savedItem, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Error while adding product to cart: {}", e.getMessage());
            return new ResponseEntity<>("Error processing request: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public List<CartItem> getCartByUserId(String userId) {
        log.info("Fetching cart for UserID={}", userId);
        return cartItemRepository.findByUserId(userId);
    }

    public List<CartItem> getAllCartItems() {
        log.info("Fetching all cart items");
        return cartItemRepository.findAll();
    }

    public void deleteCartItem(Long id) {
        log.info("Deleting cart item: ID={}", id);
        cartItemRepository.deleteById(id);
    }
}
