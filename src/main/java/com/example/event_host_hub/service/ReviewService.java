package com.example.event_host_hub.service;

import com.example.event_host_hub.exception.HostNotFoundException;
import com.example.event_host_hub.exception.InvalidDataException;
import com.example.event_host_hub.model.Review;
import com.example.event_host_hub.repository.HostRepository;
import com.example.event_host_hub.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final HostRepository hostRepository;

    public ReviewService(ReviewRepository reviewRepository, HostRepository hostRepository) {
        this.reviewRepository = reviewRepository;
        this.hostRepository = hostRepository;
    }

    public List<Review> getReviewsByHostId(int hostId) {
        return reviewRepository.findByHostId(hostId);
    }

    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    public void addReview(int hostId, Review review) {
        if (hostRepository.findById(hostId).isEmpty()) {
            throw new HostNotFoundException("Host with ID " + hostId + " not found");
        }
        if (review.getAuthorName() == null || review.getAuthorName().isBlank()) {
            throw new InvalidDataException("Author name is required");
        }
        if (review.getRating() < 1 || review.getRating() > 5) {
            throw new InvalidDataException("Rating must be between 1 and 5");
        }
        if (review.getComment() == null || review.getComment().isBlank()) {
            throw new InvalidDataException("Review comment must not be empty");
        }

        review.setHostId(hostId);
        reviewRepository.save(review);

        // Пересчитываем средний рейтинг ведущего
        List<Review> hostReviews = reviewRepository.findByHostId(hostId);
        double avg = hostReviews.stream()
                .mapToInt(Review::getRating)
                .average()
                .orElse(0.0);
        double roundedAvg = Math.round(avg * 10.0) / 10.0;
        hostRepository.updateAverageRating(hostId, roundedAvg);
    }

    public void deleteReview(int id) {
        reviewRepository.deleteById(id);
    }
}