package com.travelagency.api.controller;

import com.travelagency.api.dto.ApiResponse;
import com.travelagency.api.dto.BookingRequest;
import com.travelagency.api.model.Booking;
import com.travelagency.api.model.BookingStatus;
import com.travelagency.api.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin("*")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ApiResponse<Booking> create(@Valid @RequestBody BookingRequest request, Principal principal) {
        return ApiResponse.ok("Booking created", bookingService.create(request, principal));
    }

    @GetMapping("/mine")
    public ApiResponse<List<Booking>> mine(Principal principal) {
        return ApiResponse.ok("My bookings", bookingService.mine(principal));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<List<Booking>> all() {
        return ApiResponse.ok("Bookings loaded", bookingService.all());
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Booking> status(@PathVariable String id, @RequestParam BookingStatus status) {
        return ApiResponse.ok("Booking status updated", bookingService.updateStatus(id, status));
    }
}
