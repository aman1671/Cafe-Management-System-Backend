package com.inn.cafe.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.inn.cafe.Entity.Inventory;
import com.inn.cafe.Service.InventoryService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/inventory")
@CrossOrigin("http://localhost:4200/")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @PostMapping("/create")
    public Inventory createInventory(@RequestBody Inventory inventory) {
        return inventoryService.createInventory(inventory);
    }

    @GetMapping
    public List<Inventory> getAllInventory() {
        return inventoryService.getAllInventory();
    }

    @GetMapping("/{itemId}")
    public ResponseEntity<Inventory> getInventoryByItemId(@PathVariable Long itemId) {
        Optional<Inventory> inventory = inventoryService.getInventoryByItemId(itemId);
        return inventory.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{itemId}")
    public ResponseEntity<Inventory> updateInventory(@PathVariable Long itemId, @RequestBody Inventory inventoryDetails) {
        return ResponseEntity.ok(inventoryService.updateInventory(itemId, inventoryDetails));
    }

    @DeleteMapping("/{itemId}")
    public ResponseEntity<Void> deleteInventory(@PathVariable Long itemId) {
        inventoryService.deleteInventory(itemId);
        return ResponseEntity.noContent().build();
    }
}

