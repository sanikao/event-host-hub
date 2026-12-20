package com.example.event_host_hub.service;

import com.example.event_host_hub.exception.HostNotFoundException;
import com.example.event_host_hub.exception.InvalidDataException;
import com.example.event_host_hub.model.Host;
import com.example.event_host_hub.repository.HostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HostService {

    private final HostRepository hostRepository;

    public HostService(HostRepository hostRepository) {
        this.hostRepository = hostRepository;
    }

    public List<Host> getAllHosts() {
        return hostRepository.findAll();
    }

    public Host getHostById(int id) {
        return hostRepository.findById(id)
                .orElseThrow(() -> new HostNotFoundException("Host with ID " + id + " not found"));
    }

    public List<Host> searchHosts(String city, String language, Double maxPrice) {
        return hostRepository.search(city, language, maxPrice);
    }

    public void addHost(Host host) {
        validateHost(host);
        hostRepository.save(host);
    }

    public void updateHost(int id, Host host) {
        getHostById(id); // проверяем, существует ли ведущий
        validateHost(host);
        host.setId(id);
        hostRepository.update(host);
    }

    public void deleteHost(int id) {
        getHostById(id);
        hostRepository.deleteById(id);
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