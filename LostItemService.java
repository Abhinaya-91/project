package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.LostItem;
import com.example.demo.repository.LostItemRepository;

@Service
public class LostItemService {

    @Autowired
    private LostItemRepository lostItemRepository;

    // Save Lost Item
    public LostItem saveLostItem(LostItem lostItem) {
        return lostItemRepository.save(lostItem);
    }

    // Get All Lost Items
    public List<LostItem> getAllLostItems() {
        return lostItemRepository.findAll();
    }

    // Search Lost Items by Item Name
    public List<LostItem> searchLostItems(String itemName) {
        return lostItemRepository.findByItemNameContainingIgnoreCase(itemName);
    }
 // Get Lost Item by ID
    public LostItem getLostItemById(Long id) {
        return lostItemRepository.findById(id).orElse(null);
    }

    // Update Lost Item
    public LostItem updateLostItem(LostItem lostItem) {
        return lostItemRepository.save(lostItem);
    }

    // Delete Lost Item
    public void deleteLostItem(Long id) {
        lostItemRepository.deleteById(id);
    }
}