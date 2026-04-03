package com.project.servicecenter.repository;

import com.project.servicecenter.model.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long> {
    Optional<InventoryItem> findByPartNumber(String partNumber);
    List<InventoryItem> findByCategory(String category);
    List<InventoryItem> findByQuantityLessThanEqual(int quantity);
    List<InventoryItem> findByPartNameContainingIgnoreCase(String partName);

    @org.springframework.data.jpa.repository.Query("SELECT i FROM InventoryItem i WHERE i.quantity <= i.reorderLevel")
    List<InventoryItem> findLowStockItems();
}
