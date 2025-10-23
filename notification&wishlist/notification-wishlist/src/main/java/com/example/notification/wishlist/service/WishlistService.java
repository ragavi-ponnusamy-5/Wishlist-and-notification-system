package com.example.notification.wishlist.service;

import com.example.notification.wishlist.model.WishlistItem;
import com.example.notification.wishlist.repository.WishlistRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WishlistService {

    private final WishlistRepository wishlistRepository;

    public WishlistService(WishlistRepository wishlistRepository) {
        this.wishlistRepository = wishlistRepository;
    }

    public List<WishlistItem> getAllItems() {
        return wishlistRepository.findAll();
    }

    public void addItem(WishlistItem item) {
        wishlistRepository.save(item);
    }

    public void deleteItem(Long id) {
        wishlistRepository.deleteById(id);
    }

    public WishlistItem getItemById(Long id) {
        return wishlistRepository.findById(id).orElse(null);
    }
}
