package com.travelagency.api.service;

import com.travelagency.api.dto.BookingRequest;
import com.travelagency.api.exception.BusinessException;
import com.travelagency.api.exception.ResourceNotFoundException;
import com.travelagency.api.model.*;
import com.travelagency.api.repository.BookingRepository;
import com.travelagency.api.repository.NotificationRepository;
import com.travelagency.api.repository.TravelPackageRepository;
import com.travelagency.api.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.List;

@Service
public class BookingService {
    private final BookingRepository bookings;
    private final TravelPackageRepository packages;
    private final UserRepository users;
    private final NotificationRepository notifications;

    public BookingService(BookingRepository bookings, TravelPackageRepository packages, UserRepository users, NotificationRepository notifications) {
        this.bookings = bookings;
        this.packages = packages;
        this.users = users;
        this.notifications = notifications;
    }

    public Booking create(BookingRequest request, Principal principal) {
        User user = users.findByEmail(principal.getName()).orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
        TravelPackage p = packages.findById(request.packageId()).orElseThrow(() -> new ResourceNotFoundException("Package not found"));
        if (p.getAvailableSeats() < request.travelerCount()) throw new BusinessException("Not enough seats available");

        p.setAvailableSeats(p.getAvailableSeats() - request.travelerCount());
        packages.save(p);

        double discounted = p.getPrice() - (p.getPrice() * p.getOfferPercentage() / 100.0);
        Booking booking = new Booking();
        booking.setCustomerId(user.getId());
        booking.setPackageId(p.getPackageId());
        booking.setTravelDate(request.travelDate());
        booking.setTravelerCount(request.travelerCount());
        booking.setTotalPrice(discounted * request.travelerCount());
        booking = bookings.save(booking);
        notify(user.getId(), "Booking created: " + booking.getBookingId());
        return booking;
    }

    public Booking updateStatus(String id, BookingStatus status) {
        Booking booking = bookings.findById(id).orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
        booking.setBookingStatus(status);
        booking = bookings.save(booking);
        notify(booking.getCustomerId(), "Booking " + id + " is now " + status);
        return booking;
    }

    public List<Booking> mine(Principal principal) {
        User user = users.findByEmail(principal.getName()).orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
        return bookings.findByCustomerId(user.getId());
    }

    public List<Booking> all() {
        return bookings.findAll();
    }

    private void notify(String userId, String message) {
        Notification notification = new Notification();
        notification.setUserId(userId);
        notification.setMessage(message);
        notifications.save(notification);
    }
}
