package com.travelagency.api.repository;

import com.travelagency.api.model.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PaymentRepository extends MongoRepository<Payment, String> {
    List<Payment> findByCustomerId(String customerId);
    List<Payment> findByBookingId(String bookingId);
}
