package com.travelagency.api.config;

import com.travelagency.api.model.*;
import com.travelagency.api.repository.TravelPackageRepository;
import com.travelagency.api.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seed(UserRepository users, TravelPackageRepository packages, PasswordEncoder encoder) {
        return args -> {
            if (!users.existsByEmail("admin@travel.com")) {
                User admin = new User();
                admin.setName("Travel Admin");
                admin.setEmail("admin@travel.com");
                admin.setPassword(encoder.encode("Admin@123"));
                admin.setRole(Role.ADMIN);
                users.save(admin);
            }
            if (!users.existsByEmail("customer@travel.com")) {
                User customer = new User();
                customer.setName("Aarav Customer");
                customer.setEmail("customer@travel.com");
                customer.setPassword(encoder.encode("Customer@123"));
                customer.setRole(Role.CUSTOMER);
                users.save(customer);
            }
            if (packages.count() == 0) {
                packages.saveAll(List.of(
                        sample("Goa Beach Escape", "Goa", "4D/3N", 15999, "Sea Crown Resort", "Flight + Cab", 30, 12),
                        sample("Manali Snow Retreat", "Manali", "5D/4N", 21999, "Himalayan Nest", "Volvo Bus", 24, 8),
                        sample("Jaipur Heritage Trail", "Jaipur", "3D/2N", 12999, "Royal Haveli", "Train + Cab", 35, 10)
                ));
            }
        };
    }

    private TravelPackage sample(String name, String destination, String duration, double price, String hotel, String transport, int seats, double offer) {
        TravelPackage p = new TravelPackage();
        p.setPackageName(name);
        p.setDestination(destination);
        p.setDuration(duration);
        p.setPrice(price);
        p.setHotelName(hotel);
        p.setTransportType(transport);
        p.setAvailableSeats(seats);
        p.setOfferPercentage(offer);
        p.setRatings(4.6);
        p.setImageUrl("https://images.unsplash.com/photo-1507525428034-b723cf961d3e");
        p.setDescription("Curated travel package with hotel, transport, guided experiences, and support.");
        p.setItinerary(List.of(new ItineraryDay(1, "Arrival", "Check in and local sightseeing"), new ItineraryDay(2, "Experience", "Guided destination highlights")));
        return p;
    }
}
