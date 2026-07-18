package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.repository.FoundItemRepository;
import com.example.demo.repository.LostItemRepository;
import com.example.demo.repository.UserRepository;

@Service
public class DashboardService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private LostItemRepository lostItemRepository;

    @Autowired
    private FoundItemRepository foundItemRepository;

    public long getTotalUsers() {
        return userRepository.count();
    }

    public long getTotalLostItems() {
        return lostItemRepository.count();
    }

    public long getTotalFoundItems() {
        return foundItemRepository.count();
    }
}