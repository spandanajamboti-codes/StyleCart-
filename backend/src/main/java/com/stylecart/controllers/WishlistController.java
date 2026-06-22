package com.stylecart.controllers;

import com.stylecart.models.Product;
import com.stylecart.models.User;
import com.stylecart.models.WishlistItem;
import com.stylecart.repository.ProductRepository;
import com.stylecart.repository.UserRepository;
import com.stylecart.repository.WishlistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {

    @Autowired
    private WishlistRepository wishlistRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @GetMapping
    public ResponseEntity<?> getWishlist(Authentication authentication) {
        if (authentication == null) return ResponseEntity.status(401).body(Map.of("error", "Unauthorized"));
        User user = userRepository.findByEmail(authentication.getName()).orElse(null);
        if (user == null) return ResponseEntity.status(401).body(Map.of("error", "User not found"));

        List<WishlistItem> items = wishlistRepository.findByUserOrderByAddedAtDesc(user);
        return ResponseEntity.ok(items);
    }

    @PostMapping("/{productId}")
    public ResponseEntity<?> addToWishlist(@PathVariable Long productId, Authentication authentication) {
        if (authentication == null) return ResponseEntity.status(401).body(Map.of("error", "Unauthorized"));
        User user = userRepository.findByEmail(authentication.getName()).orElse(null);
        if (user == null) return ResponseEntity.status(401).body(Map.of("error", "User not found"));

        Optional<WishlistItem> existing = wishlistRepository.findByUserAndProductId(user, productId);
        if (existing.isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Product already in wishlist"));
        }

        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        WishlistItem item = new WishlistItem(user, product);
        wishlistRepository.save(item);

        return ResponseEntity.ok(Map.of("message", "Added to wishlist"));
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<?> removeFromWishlist(@PathVariable Long productId, Authentication authentication) {
        if (authentication == null) return ResponseEntity.status(401).body(Map.of("error", "Unauthorized"));
        User user = userRepository.findByEmail(authentication.getName()).orElse(null);
        if (user == null) return ResponseEntity.status(401).body(Map.of("error", "User not found"));

        Optional<WishlistItem> item = wishlistRepository.findByUserAndProductId(user, productId);
        if (item.isPresent()) {
            wishlistRepository.delete(item.get());
            return ResponseEntity.ok(Map.of("message", "Removed from wishlist"));
        }

        return ResponseEntity.notFound().build();
    }
}
