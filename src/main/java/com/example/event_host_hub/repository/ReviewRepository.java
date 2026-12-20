package com.example.event_host_hub.repository;

import com.example.event_host_hub.model.Review;

import java.util.List;

public interface ReviewRepository {
    List<Review> findByHostId(int hostId);
    List<Review> findAll();
    void save(Review review);
    void deleteById(int id);
}