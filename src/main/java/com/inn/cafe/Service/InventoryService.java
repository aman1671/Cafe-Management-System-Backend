package com.inn.cafe.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inn.cafe.Entity.Inventory;
import com.inn.cafe.Repository.InventoryRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    public Inventory createInventory(Inventory inventory) {
        inventory.setLastUpdated(LocalDateTime.now());
        return inventoryRepository.save(inventory);
    }

    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    public Optional<Inventory> getInventoryByItemId(Long itemId) {
        return inventoryRepository.findById(itemId);
    }

    public Inventory updateInventory(Long itemId, Inventory inventoryDetails) {
        return inventoryRepository.findById(itemId).map(inventory -> {
            inventory.setQuantity(inventoryDetails.getQuantity());
            inventory.setLastUpdated(LocalDateTime.now());
            return inventoryRepository.save(inventory);
        }).orElseThrow(() -> new RuntimeException("Item not found"));
    }

    public void deleteInventory(Long itemId) {
        inventoryRepository.deleteById(itemId);
    }
}
