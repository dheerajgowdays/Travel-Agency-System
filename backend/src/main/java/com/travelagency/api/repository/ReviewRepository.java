package com.travelagency.api.repository;

import com.travelagency.api.model.Review;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ReviewRepository extends MongoRepository<Review, String> {
    List<Review> findByPackageId(String packageId);
}
