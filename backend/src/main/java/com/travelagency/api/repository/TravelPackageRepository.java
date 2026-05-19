package com.travelagency.api.repository;

import com.travelagency.api.model.TravelPackage;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TravelPackageRepository extends MongoRepository<TravelPackage, String> {
    List<TravelPackage> findByDestinationContainingIgnoreCase(String destination);
    List<TravelPackage> findByPriceLessThanEqual(double maxPrice);
}
