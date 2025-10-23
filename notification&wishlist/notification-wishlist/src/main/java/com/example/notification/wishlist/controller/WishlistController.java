package com.example.notification.wishlist.controller;

import com.example.notification.wishlist.model.WishlistItem;
import com.example.notification.wishlist.service.NotificationService;
import com.example.notification.wishlist.service.WishlistService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/wishlist")
public class WishlistController {

    private final WishlistService wishlistService;
    private final NotificationService notificationService;

    public WishlistController(WishlistService wishlistService, NotificationService notificationService) {
        this.wishlistService = wishlistService;
        this.notificationService = notificationService;
    }

    @GetMapping
    public String viewWishlist(Model model) {
        model.addAttribute("items", wishlistService.getAllItems());
        model.addAttribute("notifications", notificationService.getAllNotifications());
        return "wishlist";
    }

    @PostMapping("/add")
    public String addItem(@RequestParam String name, @RequestParam double price) {
        WishlistItem item = new WishlistItem(name, price);
        wishlistService.addItem(item);
        notificationService.createNotification(name + " added to wishlist!");
        return "redirect:/wishlist";
    }

    @PostMapping("/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
        WishlistItem item = wishlistService.getItemById(id);
        if (item != null) {
            wishlistService.deleteItem(id);
            notificationService.createNotification(item.getName() + " removed from wishlist!");
        }
        return "redirect:/wishlist";
    }
}
