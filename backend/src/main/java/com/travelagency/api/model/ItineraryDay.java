package com.travelagency.api.model;

public class ItineraryDay {
    private int day;
    private String title;
    private String details;

    public ItineraryDay() {}
    public ItineraryDay(int day, String title, String details) {
        this.day = day;
        this.title = title;
        this.details = details;
    }
    public int getDay() { return day; }
    public void setDay(int day) { this.day = day; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
}
