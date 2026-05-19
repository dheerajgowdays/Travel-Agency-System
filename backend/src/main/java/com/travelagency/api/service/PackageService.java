package com.travelagency.api.service;

import com.travelagency.api.exception.ResourceNotFoundException;
import com.travelagency.api.model.TravelPackage;
import com.travelagency.api.repository.TravelPackageRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PackageService {
    private final TravelPackageRepository packages;

    public PackageService(TravelPackageRepository packages) {
        this.packages = packages;
    }

    public Page<TravelPackage> all(Pageable pageable) {
        return packages.findAll(pageable);
    }

    public List<TravelPackage> search(String destination, Double maxPrice) {
        if (destination != null && !destination.isBlank()) return packages.findByDestinationContainingIgnoreCase(destination);
        if (maxPrice != null) return packages.findByPriceLessThanEqual(maxPrice);
        return packages.findAll();
    }

    public TravelPackage get(String id) {
        return packages.findById(id).orElseThrow(() -> new ResourceNotFoundException("Package not found"));
    }

    public TravelPackage save(TravelPackage travelPackage) {
        return packages.save(travelPackage);
    }

    public void delete(String id) {
        packages.deleteById(id);
    }
}
