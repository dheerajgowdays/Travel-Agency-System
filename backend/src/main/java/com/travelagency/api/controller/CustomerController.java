package com.travelagency.api.controller;

import com.travelagency.api.dto.ApiResponse;
import com.travelagency.api.exception.ResourceNotFoundException;
import com.travelagency.api.model.Role;
import com.travelagency.api.model.User;
import com.travelagency.api.repository.UserRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin("*")
public class CustomerController {
    private final UserRepository users;

    public CustomerController(UserRepository users) {
        this.users = users;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<List<User>> all() {
        return ApiResponse.ok("Customers loaded", users.findByRole(Role.CUSTOMER));
    }

    @GetMapping("/profile")
    public ApiResponse<User> profile(Principal principal) {
        return ApiResponse.ok("Profile loaded", users.findByEmail(principal.getName()).orElseThrow(() -> new ResourceNotFoundException("User not found")));
    }

    @PutMapping("/profile")
    public ApiResponse<User> updateProfile(@RequestBody User update, Principal principal) {
        User user = users.findByEmail(principal.getName()).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        user.setName(update.getName());
        user.setPhone(update.getPhone());
        user.setFavoriteDestinations(update.getFavoriteDestinations());
        return ApiResponse.ok("Profile updated", users.save(user));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Void> delete(@PathVariable String id) {
        users.deleteById(id);
        return ApiResponse.ok("Customer deleted", null);
    }
}
