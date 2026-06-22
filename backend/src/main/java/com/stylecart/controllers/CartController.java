package com.stylecart.controllers;

import com.stylecart.dto.CartRequest;
import com.stylecart.dto.MessageResponse;
import com.stylecart.models.CartItem;
import com.stylecart.models.Product;
import com.stylecart.models.User;
import com.stylecart.repository.CartItemRepository;
import com.stylecart.repository.ProductRepository;
import com.stylecart.repository.UserRepository;
import com.stylecart.security.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    CartItemRepository cartItemRepository;

    @Autowired
    UserRepository userRepository;

    @Autowired
    ProductRepository productRepository;

    private User getCurrentUser() {
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userRepository.findById(userDetails.getId()).orElse(null);
    }

    @GetMapping
    public List<CartItem> getCartItems() {
        User user = getCurrentUser();
        return cartItemRepository.findByUserId(user.getId());
    }

    @PostMapping
    public ResponseEntity<?> addToCart(@RequestBody CartRequest cartRequest) {
        User user = getCurrentUser();
        Product product = productRepository.findById(cartRequest.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Optional<CartItem> existingCartItem = cartItemRepository.findByUserIdAndProductId(user.getId(), product.getId());

        if (existingCartItem.isPresent()) {
            CartItem item = existingCartItem.get();
            item.setQuantity(item.getQuantity() + cartRequest.getQuantity());
            cartItemRepository.save(item);
        } else {
            CartItem newItem = new CartItem();
            newItem.setUser(user);
            newItem.setProduct(product);
            newItem.setQuantity(cartRequest.getQuantity());
            cartItemRepository.save(newItem);
        }

        return ResponseEntity.ok(new MessageResponse("Added to cart successfully"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCartItem(@PathVariable Long id, @RequestBody CartRequest cartRequest) {
        CartItem item = cartItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));
        
        item.setQuantity(cartRequest.getQuantity());
        cartItemRepository.save(item);
        
        return ResponseEntity.ok(new MessageResponse("Cart item updated"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> removeFromCart(@PathVariable Long id) {
        cartItemRepository.deleteById(id);
        return ResponseEntity.ok(new MessageResponse("Removed from cart"));
    }

    @PutMapping("/{id}/save-for-later")
    public ResponseEntity<?> toggleSaveForLater(@PathVariable Long id) {
        CartItem item = cartItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));
        
        item.setSavedForLater(!item.isSavedForLater());
        cartItemRepository.save(item);
        
        return ResponseEntity.ok(new MessageResponse(item.isSavedForLater() ? "Saved for later" : "Moved to cart"));
    }

    @DeleteMapping
    public ResponseEntity<?> clearCart() {
        User user = getCurrentUser();
        cartItemRepository.deleteByUserId(user.getId());
        return ResponseEntity.ok(new MessageResponse("Cart cleared"));
    }
}
