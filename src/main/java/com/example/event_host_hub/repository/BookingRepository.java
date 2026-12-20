package com.example.event_host_hub.repository;

import com.example.event_host_hub.model.BookingRequest;

import java.util.List;
import java.util.Optional;

public interface BookingRepository {
    List<BookingRequest> findAll();
    List<BookingRequest> findByHostId(int hostId);
    Optional<BookingRequest> findById(int id);
    void save(BookingRequest booking);
    void updateStatus(int id, String status);
}