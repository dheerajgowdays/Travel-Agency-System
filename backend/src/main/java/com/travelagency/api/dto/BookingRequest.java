package com.travelagency.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record BookingRequest(@NotBlank String packageId, LocalDate travelDate, @Min(1) int travelerCount) {}
