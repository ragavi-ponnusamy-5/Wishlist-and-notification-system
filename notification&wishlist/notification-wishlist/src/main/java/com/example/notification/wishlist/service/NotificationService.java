package com.example.notification.wishlist.service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class NotificationService {

    private final List<String> notifications = new ArrayList<>();

    // Create new notification
    public void createNotification(String message) {
        notifications.add(message);
    }

    // Fetch and clear notifications
    public List<String> getAllNotifications() {
        List<String> temp = new ArrayList<>(notifications);
        notifications.clear(); // clear after display
        return temp;
    }
}
