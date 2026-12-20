package com.example.event_host_hub.repository;

import com.example.event_host_hub.model.Host;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcHostRepository implements HostRepository {

    private final JdbcTemplate jdbcTemplate;

    public JdbcHostRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Host> findAll() {
        String sql = "SELECT * FROM hosts ORDER BY average_rating DESC, id ASC";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Host.class));
    }

    @Override
    public Optional<Host> findById(int id) {
        String sql = "SELECT * FROM hosts WHERE id = ?";
        List<Host> result = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Host.class), id);
        return result.stream().findFirst();
    }

    @Override
    public List<Host> search(String city, String language, Double maxPrice, String category) {
        StringBuilder sql = new StringBuilder("SELECT * FROM hosts WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (city != null && !city.isBlank()) {
            sql.append(" AND LOWER(city) LIKE LOWER(?)");
            params.add("%" + city.trim() + "%");
        }
        if (language != null && !language.isBlank()) {
            sql.append(" AND LOWER(languages) LIKE LOWER(?)");
            params.add("%" + language.trim() + "%");
        }
        if (maxPrice != null && maxPrice > 0) {
            sql.append(" AND price_per_event <= ?");
            params.add(maxPrice);
        }
        if (category != null && !category.isBlank()) {
            // N:M — фильтр через связующую таблицу host_categories
            sql.append(" AND id IN (SELECT hc.host_id FROM host_categories hc"
                    + " JOIN categories c ON c.id = hc.category_id WHERE c.name = ?)");
            params.add(category);
        }

        sql.append(" ORDER BY average_rating DESC, id ASC");
        return jdbcTemplate.query(sql.toString(), new BeanPropertyRowMapper<>(Host.class), params.toArray());
    }

    @Override
    public int save(Host host) {
        String sql = """
                INSERT INTO hosts (full_name, city, languages, specialization, price_per_event, experience_years, available, average_rating)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;
        jdbcTemplate.update(
                sql,
                host.getFullName(),
                host.getCity(),
                host.getLanguages(),
                host.getSpecialization(),
                host.getPricePerEvent(),
                host.getExperienceYears(),
                host.isAvailable() ? 1 : 0,
                host.getAverageRating()
        );
        // id только что добавленного ведущего — самый большой id в таблице
        Integer newId = jdbcTemplate.queryForObject("SELECT MAX(id) FROM hosts", Integer.class);
        return newId;
    }

    @Override
    public void update(Host host) {
        String sql = """
                UPDATE hosts
                SET full_name = ?, city = ?, languages = ?, specialization = ?,
                    price_per_event = ?, experience_years = ?, available = ?
                WHERE id = ?
                """;
        jdbcTemplate.update(
                sql,
                host.getFullName(),
                host.getCity(),
                host.getLanguages(),
                host.getSpecialization(),
                host.getPricePerEvent(),
                host.getExperienceYears(),
                host.isAvailable() ? 1 : 0,
                host.getId()
        );
    }

    @Override
    public void deleteById(int id) {
        String sql = "DELETE FROM hosts WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    @Override
    public void updateAverageRating(int hostId, double avgRating) {
        String sql = "UPDATE hosts SET average_rating = ? WHERE id = ?";
        jdbcTemplate.update(sql, avgRating, hostId);
    }
}