package com.travelagency.api.dto;

import com.travelagency.api.model.PaymentMethod;
import jakarta.validation.constraints.NotBlank;

public record PaymentRequest(@NotBlank String bookingId, PaymentMethod method) {}
