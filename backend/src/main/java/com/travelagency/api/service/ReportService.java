package com.travelagency.api.service;

import com.travelagency.api.dto.DashboardStats;
import com.travelagency.api.model.Role;
import com.travelagency.api.repository.BookingRepository;
import com.travelagency.api.repository.PaymentRepository;
import com.travelagency.api.repository.TravelPackageRepository;
import com.travelagency.api.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReportService {
    private final BookingRepository bookings;
    private final TravelPackageRepository packages;
    private final UserRepository users;
    private final PaymentRepository payments;

    public ReportService(BookingRepository bookings, TravelPackageRepository packages, UserRepository users, PaymentRepository payments) {
        this.bookings = bookings;
        this.packages = packages;
        this.users = users;
        this.payments = payments;
    }

    public DashboardStats dashboard() {
        YearMonth current = YearMonth.now();
        double revenue = payments.findAll().stream()
                .filter(p -> YearMonth.from(p.getCreatedAt().atZone(java.time.ZoneId.systemDefault()).toLocalDate()).equals(current))
                .mapToDouble(p -> p.getAmount()).sum();
        return new DashboardStats(
                bookings.count(),
                packages.count(),
                users.findByRole(Role.CUSTOMER).size(),
                revenue,
                bookings.countByTravelDateGreaterThanEqual(LocalDate.now()),
                bookings.count()
        );
    }

    public Map<String, Long> popularDestinations() {
        var packageMap = packages.findAll().stream().collect(Collectors.toMap(p -> p.getPackageId(), p -> p.getDestination()));
        return bookings.findAll().stream()
                .collect(Collectors.groupingBy(b -> packageMap.getOrDefault(b.getPackageId(), "Unknown"), Collectors.counting()));
    }
}
