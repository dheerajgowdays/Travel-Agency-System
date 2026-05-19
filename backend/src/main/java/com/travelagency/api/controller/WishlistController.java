package com.travelagency.api.controller;

import com.travelagency.api.dto.ApiResponse;
import com.travelagency.api.exception.ResourceNotFoundException;
import com.travelagency.api.model.WishlistItem;
import com.travelagency.api.repository.UserRepository;
import com.travelagency.api.repository.WishlistRepository;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
@CrossOrigin("*")
public class WishlistController {
    private final WishlistRepository wishlist;
    private final UserRepository users;

    public WishlistController(WishlistRepository wishlist, UserRepository users) {
        this.wishlist = wishlist;
        this.users = users;
    }

    @GetMapping
    public ApiResponse<List<WishlistItem>> mine(Principal principal) {
        var user = users.findByEmail(principal.getName()).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return ApiResponse.ok("Wishlist loaded", wishlist.findByCustomerId(user.getId()));
    }

    @PostMapping("/{packageId}")
    public ApiResponse<WishlistItem> add(@PathVariable String packageId, Principal principal) {
        var user = users.findByEmail(principal.getName()).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        WishlistItem item = new WishlistItem();
        item.setCustomerId(user.getId());
        item.setPackageId(packageId);
        return ApiResponse.ok("Added to wishlist", wishlist.save(item));
    }

    @DeleteMapping("/{packageId}")
    public ApiResponse<Void> remove(@PathVariable String packageId, Principal principal) {
        var user = users.findByEmail(principal.getName()).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        wishlist.deleteByCustomerIdAndPackageId(user.getId(), packageId);
        return ApiResponse.ok("Removed from wishlist", null);
    }
}
