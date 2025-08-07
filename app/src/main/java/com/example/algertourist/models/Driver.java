package com.example.algertourist.models;

public class Driver {
    private String id;
    private String name;
    private String carModel;
    private String carYear;
    private String carColor;
    private String licensePlate;
    private float rating;
    private int reviewCount;
    private String distance;
    private String eta;
    private boolean isAvailable;
    private double latitude;
    private double longitude;
    private String profileImage;
    private String rideType; // standard, comfort, premium
    
    public Driver() {}
    
    public Driver(String id, String name, String carModel, String carYear, 
                 float rating, int reviewCount, String distance, String eta) {
        this.id = id;
        this.name = name;
        this.carModel = carModel;
        this.carYear = carYear;
        this.rating = rating;
        this.reviewCount = reviewCount;
        this.distance = distance;
        this.eta = eta;
        this.isAvailable = true;
        this.rideType = "standard";
    }
    
    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getCarModel() { return carModel; }
    public void setCarModel(String carModel) { this.carModel = carModel; }
    
    public String getCarYear() { return carYear; }
    public void setCarYear(String carYear) { this.carYear = carYear; }
    
    public String getCarColor() { return carColor; }
    public void setCarColor(String carColor) { this.carColor = carColor; }
    
    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }
    
    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }
    
    public int getReviewCount() { return reviewCount; }
    public void setReviewCount(int reviewCount) { this.reviewCount = reviewCount; }
    
    public String getDistance() { return distance; }
    public void setDistance(String distance) { this.distance = distance; }
    
    public String getEta() { return eta; }
    public void setEta(String eta) { this.eta = eta; }
    
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
    
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
    
    public String getProfileImage() { return profileImage; }
    public void setProfileImage(String profileImage) { this.profileImage = profileImage; }
    
    public String getRideType() { return rideType; }
    public void setRideType(String rideType) { this.rideType = rideType; }
}