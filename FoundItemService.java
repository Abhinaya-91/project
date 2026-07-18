package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.FoundItem;
import com.example.demo.repository.FoundItemRepository;

@Service
public class FoundItemService {

    @Autowired
    private FoundItemRepository foundItemRepository;

    // Save Found Item
    public FoundItem saveFoundItem(FoundItem foundItem) {
        return foundItemRepository.save(foundItem);
    }

    // Get All Found Items
    public List<FoundItem> getAllFoundItems() {
        return foundItemRepository.findAll();
    }

    // Search Found Items by Item Name
    public List<FoundItem> searchFoundItems(String itemName) {
        return foundItemRepository.findByItemNameContainingIgnoreCase(itemName);
    }
 // Get Found Item by ID
    public FoundItem getFoundItemById(Long id) {
        return foundItemRepository.findById(id).orElse(null);
    }

    // Update Found Item
    public FoundItem updateFoundItem(FoundItem foundItem) {
        return foundItemRepository.save(foundItem);
    }

    // Delete Found Item
    public void deleteFoundItem(Long id) {
        foundItemRepository.deleteById(id);
    }
}