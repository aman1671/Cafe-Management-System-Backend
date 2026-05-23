package com.inn.cafe.DTO;


import java.time.LocalDateTime;

public class InventoryDTO {

    private Long itemId;
    private int quantity;
    private LocalDateTime lastUpdated;

   
    public InventoryDTO() {}

    public InventoryDTO(Long itemId, int quantity, LocalDateTime lastUpdated) {
        this.itemId = itemId;
        this.quantity = quantity;
        this.lastUpdated = lastUpdated;
    }

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
}
