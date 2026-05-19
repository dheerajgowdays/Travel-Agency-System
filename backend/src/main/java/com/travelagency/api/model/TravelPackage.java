package com.travelagency.api.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document("packages")
public class TravelPackage {
    @Id
    private String packageId;
    @NotBlank
    private String packageName;
    private String destination;
    private String description;
    private String duration;
    @Min(0)
    private double price;
    private String hotelName;
    private String transportType;
    @Min(0)
    private int availableSeats;
    private String imageUrl;
    private List<ItineraryDay> itinerary = new ArrayList<>();
    private double ratings;
    private double offerPercentage;
    private boolean active = true;

    public String getPackageId() { return packageId; }
    public void setPackageId(String packageId) { this.packageId = packageId; }
    public String getPackageName() { return packageName; }
    public void setPackageName(String packageName) { this.packageName = packageName; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getHotelName() { return hotelName; }
    public void setHotelName(String hotelName) { this.hotelName = hotelName; }
    public String getTransportType() { return transportType; }
    public void setTransportType(String transportType) { this.transportType = transportType; }
    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public List<ItineraryDay> getItinerary() { return itinerary; }
    public void setItinerary(List<ItineraryDay> itinerary) { this.itinerary = itinerary; }
    public double getRatings() { return ratings; }
    public void setRatings(double ratings) { this.ratings = ratings; }
    public double getOfferPercentage() { return offerPercentage; }
    public void setOfferPercentage(double offerPercentage) { this.offerPercentage = offerPercentage; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
