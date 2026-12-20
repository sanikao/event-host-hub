package com.example.event_host_hub.repository;

import com.example.event_host_hub.model.Host;

import java.util.List;
import java.util.Optional;

public interface HostRepository {
    List<Host> findAll();
    Optional<Host> findById(int id);
    List<Host> search(String city, String language, Double maxPrice, String category);
    int save(Host host); // возвращает id нового ведущего
    void update(Host host);
    void deleteById(int id);
    void updateAverageRating(int hostId, double avgRating);
}