package com.travelagency.api.controller;

import com.travelagency.api.dto.ApiResponse;
import com.travelagency.api.model.TravelPackage;
import com.travelagency.api.service.PackageService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/packages")
@CrossOrigin("*")
public class PackageController {
    private final PackageService packageService;

    public PackageController(PackageService packageService) {
        this.packageService = packageService;
    }

    @GetMapping
    public ApiResponse<Page<TravelPackage>> all(Pageable pageable) {
        return ApiResponse.ok("Packages loaded", packageService.all(pageable));
    }

    @GetMapping("/search")
    public ApiResponse<List<TravelPackage>> search(@RequestParam(required = false) String destination,
                                                   @RequestParam(required = false) Double maxPrice) {
        return ApiResponse.ok("Search complete", packageService.search(destination, maxPrice));
    }

    @GetMapping("/{id}")
    public ApiResponse<TravelPackage> get(@PathVariable String id) {
        return ApiResponse.ok("Package loaded", packageService.get(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<TravelPackage> create(@Valid @RequestBody TravelPackage travelPackage) {
        return ApiResponse.ok("Package created", packageService.save(travelPackage));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<TravelPackage> update(@PathVariable String id, @Valid @RequestBody TravelPackage travelPackage) {
        travelPackage.setPackageId(id);
        return ApiResponse.ok("Package updated", packageService.save(travelPackage));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<Void> delete(@PathVariable String id) {
        packageService.delete(id);
        return ApiResponse.ok("Package deleted", null);
    }
}
