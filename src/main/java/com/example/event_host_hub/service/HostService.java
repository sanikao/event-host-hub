package com.example.event_host_hub.service;

import com.example.event_host_hub.exception.HostNotFoundException;
import com.example.event_host_hub.exception.InvalidDataException;
import com.example.event_host_hub.model.Category;
import com.example.event_host_hub.model.Host;
import com.example.event_host_hub.repository.CategoryRepository;
import com.example.event_host_hub.repository.HostRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class HostService {

    private final HostRepository hostRepository;
    private final CategoryRepository categoryRepository;

    public HostService(HostRepository hostRepository, CategoryRepository categoryRepository) {
        this.hostRepository = hostRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Host> getAllHosts() {
        return withCategories(hostRepository.findAll());
    }

    public Host getHostById(int id) {
        Host host = hostRepository.findById(id)
                .orElseThrow(() -> new HostNotFoundException("Host with ID " + id + " not found"));
        host.setCategories(categoryRepository.findByHostId(id));
        return host;
    }

    public List<Host> searchHosts(String city, String language, Double maxPrice, String category) {
        return withCategories(hostRepository.search(city, language, maxPrice, category));
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public void addHost(Host host, List<Integer> categoryIds) {
        validateHost(host);
        int newId = hostRepository.save(host);
        categoryRepository.replaceHostCategories(newId, safeList(categoryIds));
    }

    public void updateHost(int id, Host host, List<Integer> categoryIds) {
        getHostById(id); // проверяем, существует ли ведущий
        validateHost(host);
        host.setId(id);
        hostRepository.update(host);
        categoryRepository.replaceHostCategories(id, safeList(categoryIds));
    }

    public void deleteHost(int id) {
        getHostById(id);
        hostRepository.deleteById(id);
    }

    // Каждому ведущему из списка подгружаем его категории
    private List<Host> withCategories(List<Host> hosts) {
        for (Host host : hosts) {
            host.setCategories(categoryRepository.findByHostId(host.getId()));
        }
        return hosts;
    }

    // Если в форме не отметили ни одной категории, Spring передаёт null
    private List<Integer> safeList(List<Integer> categoryIds) {
        return categoryIds == null ? new ArrayList<>() : categoryIds;
    }

    private void validateHost(Host host) {
        if (host.getFullName() == null || host.getFullName().isBlank()) {
            throw new InvalidDataException("Host full name must not be empty");
        }
        if (host.getCity() == null || host.getCity().isBlank()) {
            throw new InvalidDataException("City must not be empty");
        }
        if (host.getPricePerEvent() <= 0) {
            throw new InvalidDataException("Price per event must be greater than 0");
        }
        if (host.getExperienceYears() < 0) {
            throw new InvalidDataException("Experience years cannot be negative");
        }
    }
}