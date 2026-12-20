package com.example.event_host_hub.controller;

import com.example.event_host_hub.model.BookingRequest;
import com.example.event_host_hub.model.Host;
import com.example.event_host_hub.model.Review;
import com.example.event_host_hub.service.BookingService;
import com.example.event_host_hub.service.HostService;
import com.example.event_host_hub.service.ReviewService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/hosts")
public class CustomerController {

    private final HostService hostService;
    private final ReviewService reviewService;
    private final BookingService bookingService;

    public CustomerController(HostService hostService, ReviewService reviewService, BookingService bookingService) {
        this.hostService = hostService;
        this.reviewService = reviewService;
        this.bookingService = bookingService;
    }

    @GetMapping
    public String catalog(@RequestParam(required = false) String city,
                          @RequestParam(required = false) String language,
                          @RequestParam(required = false) Double maxPrice,
                          @RequestParam(required = false) String category,
                          Model model) {
        boolean hasFilter = (city != null && !city.isBlank())
                || (language != null && !language.isBlank())
                || (maxPrice != null && maxPrice > 0)
                || (category != null && !category.isBlank());

        model.addAttribute("hosts", hasFilter ? hostService.searchHosts(city, language, maxPrice, category) : hostService.getAllHosts());
        model.addAttribute("city", city);
        model.addAttribute("language", language);
        model.addAttribute("maxPrice", maxPrice);
        model.addAttribute("category", category);
        model.addAttribute("categories", hostService.getAllCategories());
        return "hosts";
    }

    @GetMapping("/{id}")
    public String hostDetails(@PathVariable int id,
                              @RequestParam(defaultValue = "5") int hours,
                              Model model) {
        Host host = hostService.getHostById(id);
        model.addAttribute("host", host);
        model.addAttribute("hours", hours);
        model.addAttribute("estimatedPrice", host.estimatePriceForHours(hours));
        model.addAttribute("reviews", reviewService.getReviewsByHostId(id));
        model.addAttribute("bookings", bookingService.getBookingsByHostId(id));
        model.addAttribute("newReview", new Review());
        model.addAttribute("newBooking", new BookingRequest());
        return "host-details";
    }

    @PostMapping("/{id}/reviews")
    public String addReview(@PathVariable int id, @ModelAttribute("newReview") Review review) {
        reviewService.addReview(id, review);
        return "redirect:/hosts/" + id;
    }

    @PostMapping("/{id}/bookings")
    public String createBooking(@PathVariable int id, @ModelAttribute("newBooking") BookingRequest booking) {
        bookingService.createBooking(id, booking);
        return "redirect:/hosts/" + id;
    }
}