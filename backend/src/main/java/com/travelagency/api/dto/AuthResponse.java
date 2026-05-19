package com.travelagency.api.dto;

import com.travelagency.api.model.Role;

public record AuthResponse(String token, String userId, String name, String email, Role role) {}
