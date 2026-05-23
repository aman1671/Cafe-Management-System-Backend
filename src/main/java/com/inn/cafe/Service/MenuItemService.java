package com.inn.cafe.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inn.cafe.Entity.MenuItem;
import com.inn.cafe.Repository.MenuItemRepository;

import java.util.List;
import java.util.Optional;

@Service
public class MenuItemService {

    @Autowired
    private MenuItemRepository menuItemRepository;

    public MenuItem createMenuItem(MenuItem menuItem) {
        return menuItemRepository.save(menuItem);
    }

    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }

    public Optional<MenuItem> getMenuItemById(Long itemId) {
        return menuItemRepository.findById(itemId);
    }

    public MenuItem updateMenuItem(Long itemId, MenuItem menuItemDetails) {
        return menuItemRepository.findById(itemId).map(menuItem -> {
            menuItem.setItemName(menuItemDetails.getItemName());
            menuItem.setDescription(menuItemDetails.getDescription());
            menuItem.setPrice(menuItemDetails.getPrice());
            menuItem.setAvailabilityStatus(menuItemDetails.getAvailabilityStatus());
            return menuItemRepository.save(menuItem);
        }).orElseThrow(() -> new RuntimeException("MenuItem not found"));
    }

    public void deleteMenuItem(Long itemId) {
        menuItemRepository.deleteById(itemId);
    }

    public List<MenuItem> getMenuItemsByAvailabilityStatus(String availabilityStatus) {
        return menuItemRepository.findByAvailabilityStatus(availabilityStatus);
    }
}
