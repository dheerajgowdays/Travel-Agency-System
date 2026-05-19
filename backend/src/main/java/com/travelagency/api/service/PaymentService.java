package com.travelagency.api.service;

import com.travelagency.api.dto.PaymentRequest;
import com.travelagency.api.exception.ResourceNotFoundException;
import com.travelagency.api.model.*;
import com.travelagency.api.repository.BookingRepository;
import com.travelagency.api.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PaymentService {
    private final PaymentRepository payments;
    private final BookingRepository bookings;

    public PaymentService(PaymentRepository payments, BookingRepository bookings) {
        this.payments = payments;
        this.bookings = bookings;
    }

    public Payment pay(PaymentRequest request) {
        Booking booking = bookings.findById(request.bookingId()).orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
        double gst = booking.getTotalPrice() * 0.05;
        Payment payment = new Payment();
        payment.setBookingId(booking.getBookingId());
        payment.setCustomerId(booking.getCustomerId());
        payment.setAmount(booking.getTotalPrice() + gst);
        payment.setGstAmount(gst);
        payment.setMethod(request.method() == null ? PaymentMethod.UPI : request.method());
        payment.setTransactionId("TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        payment = payments.save(payment);
        booking.setPaymentStatus(PaymentStatus.PAID);
        booking.setBookingStatus(BookingStatus.CONFIRMED);
        bookings.save(booking);
        return payment;
    }

    public List<Payment> all() {
        return payments.findAll();
    }
}
