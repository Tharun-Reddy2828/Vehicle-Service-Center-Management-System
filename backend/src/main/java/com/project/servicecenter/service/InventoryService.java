package com.project.servicecenter.service;

import com.project.servicecenter.exception.ResourceNotFoundException;
import com.project.servicecenter.model.InventoryItem;
import com.project.servicecenter.repository.InventoryItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InventoryService {

    private final InventoryItemRepository inventoryRepository;

    public InventoryService(InventoryItemRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public List<InventoryItem> getAllItems() {
        return inventoryRepository.findAll();
    }

    public InventoryItem getItemById(Long id) {
        return inventoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("InventoryItem", id));
    }

    public List<InventoryItem> getLowStockItems() {
        return inventoryRepository.findLowStockItems();
    }

    public List<InventoryItem> searchItems(String query) {
        return inventoryRepository.findByPartNameContainingIgnoreCase(query);
    }

    public List<InventoryItem> getByCategory(String category) {
        return inventoryRepository.findByCategory(category);
    }

    @Transactional
    public InventoryItem createItem(InventoryItem item) {
        return inventoryRepository.save(item);
    }

    @Transactional
    public InventoryItem updateItem(Long id, InventoryItem updated) {
        InventoryItem item = getItemById(id);
        item.setPartName(updated.getPartName());
        item.setPartNumber(updated.getPartNumber());
        item.setCategory(updated.getCategory());
        item.setSupplier(updated.getSupplier());
        item.setQuantity(updated.getQuantity());
        item.setReorderLevel(updated.getReorderLevel());
        item.setUnitPrice(updated.getUnitPrice());
        item.setSellingPrice(updated.getSellingPrice());
        item.setLocation(updated.getLocation());
        return inventoryRepository.save(item);
    }

    @Transactional
    public InventoryItem updateStock(Long id, int quantityChange) {
        InventoryItem item = getItemById(id);
        int newQty = item.getQuantity() + quantityChange;
        if (newQty < 0) throw new IllegalArgumentException("Insufficient stock for item: " + item.getPartName());
        item.setQuantity(newQty);
        return inventoryRepository.save(item);
    }

    @Transactional
    public void deleteItem(Long id) {
        inventoryRepository.deleteById(id);
    }
}
