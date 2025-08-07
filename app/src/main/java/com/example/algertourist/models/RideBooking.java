package com.example.algertourist.models;

import java.util.Date;

public class RideBooking {
    private String id;
    private String userId;
    private String driverId;
    private String pickupAddress;
    private String destinationAddress;
    private double pickupLatitude;
    private double pickupLongitude;
    private double destinationLatitude;
    private double destinationLongitude;
    private String rideType;
    private String status; // requested, accepted, in_progress, completed, cancelled
    private double estimatedPrice;
    private double actualPrice;
    private Date bookingTime;
    private Date pickupTime;
    private Date completionTime;
    private String paymentMethod;
    private boolean isPaid;
    
    public RideBooking() {}
    
    public RideBooking(String userId, String pickupAddress, String destinationAddress,
                      double pickupLat, double pickupLng, double destLat, double destLng,
                      String rideType) {
        this.userId = userId;
        this.pickupAddress = pickupAddress;
        this.destinationAddress = destinationAddress;
        this.pickupLatitude = pickupLat;
        this.pickupLongitude = pickupLng;
        this.destinationLatitude = destLat;
        this.destinationLongitude = destLng;
        this.rideType = rideType;
        this.status = "requested";
        this.bookingTime = new Date();
        this.isPaid = false;
    }
    
    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    
    public String getDriverId() { return driverId; }
    public void setDriverId(String driverId) { this.driverId = driverId; }
    
    public String getPickupAddress() { return pickupAddress; }
    public void setPickupAddress(String pickupAddress) { this.pickupAddress = pickupAddress; }
    
    public String getDestinationAddress() { return destinationAddress; }
    public void setDestinationAddress(String destinationAddress) { this.destinationAddress = destinationAddress; }
    
    public double getPickupLatitude() { return pickupLatitude; }
    public void setPickupLatitude(double pickupLatitude) { this.pickupLatitude = pickupLatitude; }
    
    public double getPickupLongitude() { return pickupLongitude; }
    public void setPickupLongitude(double pickupLongitude) { this.pickupLongitude = pickupLongitude; }
    
    public double getDestinationLatitude() { return destinationLatitude; }
    public void setDestinationLatitude(double destinationLatitude) { this.destinationLatitude = destinationLatitude; }
    
    public double getDestinationLongitude() { return destinationLongitude; }
    public void setDestinationLongitude(double destinationLongitude) { this.destinationLongitude = destinationLongitude; }
    
    public String getRideType() { return rideType; }
    public void setRideType(String rideType) { this.rideType = rideType; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public double getEstimatedPrice() { return estimatedPrice; }
    public void setEstimatedPrice(double estimatedPrice) { this.estimatedPrice = estimatedPrice; }
    
    public double getActualPrice() { return actualPrice; }
    public void setActualPrice(double actualPrice) { this.actualPrice = actualPrice; }
    
    public Date getBookingTime() { return bookingTime; }
    public void setBookingTime(Date bookingTime) { this.bookingTime = bookingTime; }
    
    public Date getPickupTime() { return pickupTime; }
    public void setPickupTime(Date pickupTime) { this.pickupTime = pickupTime; }
    
    public Date getCompletionTime() { return completionTime; }
    public void setCompletionTime(Date completionTime) { this.completionTime = completionTime; }
    
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    
    public boolean isPaid() { return isPaid; }
    public void setPaid(boolean paid) { isPaid = paid; }
}