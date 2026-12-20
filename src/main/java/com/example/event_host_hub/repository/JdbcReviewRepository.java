package com.example.event_host_hub.repository;

import com.example.event_host_hub.model.Review;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JdbcReviewRepository implements ReviewRepository {

    private final JdbcTemplate jdbcTemplate;

    public JdbcReviewRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Review> findByHostId(int hostId) {
        String sql = "SELECT * FROM reviews WHERE host_id = ? ORDER BY id DESC";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Review.class), hostId);
    }

    @Override
    public List<Review> findAll() {
        String sql = "SELECT * FROM reviews ORDER BY id DESC";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Review.class));
    }

    @Override
    public void save(Review review) {
        String sql = "INSERT INTO reviews (host_id, author_name, event_type, rating, comment) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(
                sql,
                review.getHostId(),
                review.getAuthorName(),
                review.getEventType(),
                review.getRating(),
                review.getComment()
        );
    }

    @Override
    public void deleteById(int id) {
        String sql = "DELETE FROM reviews WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}