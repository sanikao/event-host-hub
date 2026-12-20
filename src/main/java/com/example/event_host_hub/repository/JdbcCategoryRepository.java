package com.example.event_host_hub.repository;

import com.example.event_host_hub.model.Category;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JdbcCategoryRepository implements CategoryRepository {

    private final JdbcTemplate jdbcTemplate;

    public JdbcCategoryRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Category> findAll() {
        String sql = "SELECT * FROM categories ORDER BY name";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Category.class));
    }

    // N:M — берём категории ведущего через связующую таблицу host_categories
    @Override
    public List<Category> findByHostId(int hostId) {
        String sql = """
                SELECT c.* FROM categories c
                JOIN host_categories hc ON c.id = hc.category_id
                WHERE hc.host_id = ?
                ORDER BY c.name
                """;
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Category.class), hostId);
    }

    // Удаляем старые связи ведущего и записываем новые
    @Override
    public void replaceHostCategories(int hostId, List<Integer> categoryIds) {
        jdbcTemplate.update("DELETE FROM host_categories WHERE host_id = ?", hostId);
        for (Integer categoryId : categoryIds) {
            jdbcTemplate.update("INSERT INTO host_categories (host_id, category_id) VALUES (?, ?)", hostId, categoryId);
        }
    }
}
