package com.example.event_host_hub.controller;

import com.example.event_host_hub.model.Host;
import com.example.event_host_hub.service.BookingService;
import com.example.event_host_hub.service.HostService;
import com.example.event_host_hub.service.ReviewService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final HostService hostService;
    private final BookingService bookingService;
    private final ReviewService reviewService;

    public AdminController(HostService hostService, BookingService bookingService, ReviewService reviewService) {
        this.hostService = hostService;
        this.bookingService = bookingService;
        this.reviewService = reviewService;
    }

    @GetMapping("/hosts")
    public String manageHosts(Model model) {
        model.addAttribute("hosts", hostService.getAllHosts());
        model.addAttribute("newHost", new Host());
        model.addAttribute("categories", hostService.getAllCategories());
        return "admin-hosts";
    }

    @PostMapping("/hosts/add")
    public String addHost(@ModelAttribute("newHost") Host host,
                          @RequestParam(required = false) List<Integer> categoryIds) {
        hostService.addHost(host, categoryIds);
        return "redirect:/admin/hosts";
    }

    @GetMapping("/hosts/edit/{id}")
    public String editHostForm(@PathVariable int id, Model model) {
        model.addAttribute("host", hostService.getHostById(id));
        model.addAttribute("categories", hostService.getAllCategories());
        return "admin-edit-host";
    }

    @PostMapping("/hosts/update/{id}")
    public String updateHost(@PathVariable int id, @ModelAttribute("host") Host host,
                             @RequestParam(required = false) List<Integer> categoryIds) {
        hostService.updateHost(id, host, categoryIds);
        return "redirect:/admin/hosts";
    }

    @GetMapping("/hosts/delete/{id}")
    public String deleteHost(@PathVariable int id) {
        hostService.deleteHost(id);
        return "redirect:/admin/hosts";
    }

    @GetMapping("/bookings")
    public String manageBookings(Model model) {
        model.addAttribute("bookings", bookingService.getAllBookings());
        model.addAttribute("reviews", reviewService.getAllReviews());
        return "admin-bookings";
    }

    @PostMapping("/bookings/{id}/status")
    public String updateBookingStatus(@PathVariable int id, @RequestParam String status) {
        bookingService.updateStatus(id, status);
        return "redirect:/admin/bookings";
    }

    @GetMapping("/reviews/delete/{id}")
    public String deleteReview(@PathVariable int id) {
        reviewService.deleteReview(id);
        return "redirect:/admin/bookings";
    }
}