package com.example.event_host_hub.service;

import com.example.event_host_hub.exception.InvalidDataException;
import com.example.event_host_hub.model.BookingRequest;
import com.example.event_host_hub.model.Host;
import com.example.event_host_hub.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final HostService hostService;

    public BookingService(BookingRepository bookingRepository, HostService hostService) {
        this.bookingRepository = bookingRepository;
        this.hostService = hostService;
    }

    public List<BookingRequest> getAllBookings() {
        return bookingRepository.findAll();
    }

    public List<BookingRequest> getBookingsByHostId(int hostId) {
        return bookingRepository.findByHostId(hostId);
    }

    public void createBooking(int hostId, BookingRequest booking) {
        Host host = hostService.getHostById(hostId);
        if (!host.isAvailable()) {
            throw new InvalidDataException("Selected host is currently unavailable for booking");
        }
        if (booking.getClientName() == null || booking.getClientName().isBlank()) {
            throw new InvalidDataException("Client name is required");
        }
        if (booking.getClientPhone() == null || booking.getClientPhone().isBlank()) {
            throw new InvalidDataException("Client phone is required");
        }
        if (booking.getEventDate() == null || booking.getEventDate().isBlank()) {
            throw new InvalidDataException("Event date is required");
        }

        booking.setHostId(hostId);
        booking.setStatus("PENDING");
        bookingRepository.save(booking);
    }

    public void updateStatus(int bookingId, String status) {
        if (!"APPROVED".equals(status) && !"REJECTED".equals(status) && !"PENDING".equals(status)) {
            throw new InvalidDataException("Invalid booking status");
        }
        bookingRepository.updateStatus(bookingId, status);
    }
}