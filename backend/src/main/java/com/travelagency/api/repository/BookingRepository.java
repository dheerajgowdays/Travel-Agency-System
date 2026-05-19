package com.travelagency.api.repository;

import com.travelagency.api.model.Booking;
import com.travelagency.api.model.BookingStatus;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends MongoRepository<Booking, String> {
    List<Booking> findByCustomerId(String customerId);
    long countByTravelDateGreaterThanEqual(LocalDate date);
    long countByBookingStatus(BookingStatus status);
}
