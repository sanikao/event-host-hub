package com.example.event_host_hub.repository;

import com.example.event_host_hub.model.BookingRequest;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JdbcBookingRepository implements BookingRepository {

    private final JdbcTemplate jdbcTemplate;

    public JdbcBookingRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<BookingRequest> findAll() {
        String sql = "SELECT * FROM bookings ORDER BY id DESC";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(BookingRequest.class));
    }

    @Override
    public List<BookingRequest> findByHostId(int hostId) {
        String sql = "SELECT * FROM bookings WHERE host_id = ? ORDER BY id DESC";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(BookingRequest.class), hostId);
    }

    @Override
    public Optional<BookingRequest> findById(int id) {
        String sql = "SELECT * FROM bookings WHERE id = ?";
        List<BookingRequest> result = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(BookingRequest.class), id);
        return result.stream().findFirst();
    }

    @Override
    public void save(BookingRequest booking) {
        String sql = "INSERT INTO bookings (host_id, client_name, client_phone, event_date, event_type, status) VALUES (?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(
                sql,
                booking.getHostId(),
                booking.getClientName(),
                booking.getClientPhone(),
                booking.getEventDate(),
                booking.getEventType(),
                booking.getStatus()
        );
    }

    @Override
    public void updateStatus(int id, String status) {
        String sql = "UPDATE bookings SET status = ? WHERE id = ?";
        jdbcTemplate.update(sql, status, id);
    }
}