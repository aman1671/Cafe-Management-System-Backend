package com.inn.cafe.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.inn.cafe.Entity.MenuItem;
import com.inn.cafe.Service.MenuItemService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/menu-items")

@CrossOrigin("http://localhost:4200/")
public class MenuItemController {

    @Autowired
    private MenuItemService menuItemService;

    @PostMapping("/create")
    public MenuItem createMenuItem(@RequestBody MenuItem menuItem) {
        return menuItemService.createMenuItem(menuItem);
    }

    @GetMapping
    public List<MenuItem> getAllMenuItems() {
        return menuItemService.getAllMenuItems();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> getMenuItemById(@PathVariable Long id) {
        Optional<MenuItem> menuItem = menuItemService.getMenuItemById(id);
        return menuItem.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<MenuItem> updateMenuItem(@PathVariable Long id, @RequestBody MenuItem menuItemDetails) {
        return ResponseEntity.ok(menuItemService.updateMenuItem(id, menuItemDetails));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenuItem(@PathVariable Long id) {
        menuItemService.deleteMenuItem(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/status/{status}")
    public List<MenuItem> getMenuItemsByAvailabilityStatus(@PathVariable String status) {
        return menuItemService.getMenuItemsByAvailabilityStatus(status);
    }
}
