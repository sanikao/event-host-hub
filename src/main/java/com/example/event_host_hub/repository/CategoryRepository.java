package com.example.event_host_hub.repository;

import com.example.event_host_hub.model.Category;

import java.util.List;

public interface CategoryRepository {
    List<Category> findAll();
    List<Category> findByHostId(int hostId);
    void replaceHostCategories(int hostId, List<Integer> categoryIds);
}
