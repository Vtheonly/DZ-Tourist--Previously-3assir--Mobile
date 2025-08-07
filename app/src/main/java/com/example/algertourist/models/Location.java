package com.example.algertourist.models;

import android.os.Parcel;
import android.os.Parcelable;

public class Location implements Parcelable {
    private String id;
    private String name;
    private String description;
    private String type;
    private String image;
    private String phone;
    private String email;
    private double latitude;
    private double longitude;
    private String openingHours;
    private float rating;
    private int reviewCount;
    private boolean isFavorite;
    
    public Location() {}
    
    public Location(String id, String name, String description, String type, 
                   String image, String phone, String email, double latitude, 
                   double longitude, String openingHours) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.type = type;
        this.image = image;
        this.phone = phone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.openingHours = openingHours;
        this.rating = 0.0f;
        this.reviewCount = 0;
        this.isFavorite = false;
    }
    
    protected Location(Parcel in) {
        id = in.readString();
        name = in.readString();
        description = in.readString();
        type = in.readString();
        image = in.readString();
        phone = in.readString();
        email = in.readString();
        latitude = in.readDouble();
        longitude = in.readDouble();
        openingHours = in.readString();
        rating = in.readFloat();
        reviewCount = in.readInt();
        isFavorite = in.readByte() != 0;
    }
    
    public static final Creator<Location> CREATOR = new Creator<Location>() {
        @Override
        public Location createFromParcel(Parcel in) {
            return new Location(in);
        }
        
        @Override
        public Location[] newArray(int size) {
            return new Location[size];
        }
    };
    
    @Override
    public int describeContents() {
        return 0;
    }
    
    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(id);
        dest.writeString(name);
        dest.writeString(description);
        dest.writeString(type);
        dest.writeString(image);
        dest.writeString(phone);
        dest.writeString(email);
        dest.writeDouble(latitude);
        dest.writeDouble(longitude);
        dest.writeString(openingHours);
        dest.writeFloat(rating);
        dest.writeInt(reviewCount);
        dest.writeByte((byte) (isFavorite ? 1 : 0));
    }
    
    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
    
    public String getOpeningHours() { return openingHours; }
    public void setOpeningHours(String openingHours) { this.openingHours = openingHours; }
    
    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }
    
    public int getReviewCount() { return reviewCount; }
    public void setReviewCount(int reviewCount) { this.reviewCount = reviewCount; }
    
    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }
}