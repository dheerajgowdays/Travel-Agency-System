package com.travelagency.api.controller;

import com.travelagency.api.dto.ApiResponse;
import com.travelagency.api.dto.PaymentRequest;
import com.travelagency.api.model.Payment;
import com.travelagency.api.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin("*")
public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ApiResponse<Payment> pay(@Valid @RequestBody PaymentRequest request) {
        return ApiResponse.ok("Payment successful", paymentService.pay(request));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<List<Payment>> all() {
        return ApiResponse.ok("Payments loaded", paymentService.all());
    }
}
