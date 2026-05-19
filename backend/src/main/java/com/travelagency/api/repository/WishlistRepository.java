package com.travelagency.api.repository;

import com.travelagency.api.model.WishlistItem;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface WishlistRepository extends MongoRepository<WishlistItem, String> {
    List<WishlistItem> findByCustomerId(String customerId);
    void deleteByCustomerIdAndPackageId(String customerId, String packageId);
}
