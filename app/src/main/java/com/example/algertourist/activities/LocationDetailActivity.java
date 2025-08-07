package com.example.algertourist.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.bumptech.glide.Glide;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.algertourist.MainActivity;
import com.example.algertourist.R;
import com.example.algertourist.models.Location;

public class LocationDetailActivity extends AppCompatActivity {
    
    private Location location;
    private ImageView locationImage;
    private TextView locationName;
    private TextView locationType;
    private TextView locationRating;
    private TextView locationDescription;
    private TextView locationHours;
    private TextView locationPhone;
    private TextView locationEmail;
    private MaterialButton callButton;
    private MaterialButton emailButton;
    private FloatingActionButton getRideFab;
    private ImageView favoriteIcon;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_location_detail);
        
        // Get location from intent
        location = getIntent().getParcelableExtra("location");
        if (location == null) {
            finish();
            return;
        }
        
        initializeViews();
        setupToolbar();
        populateLocationData();
        setupClickListeners();
    }
    
    private void initializeViews() {
        locationImage = findViewById(R.id.location_image);
        locationName = findViewById(R.id.location_name);
        locationType = findViewById(R.id.location_type);
        locationRating = findViewById(R.id.location_rating);
        locationDescription = findViewById(R.id.location_description);
        locationHours = findViewById(R.id.location_hours);
        locationPhone = findViewById(R.id.location_phone);
        locationEmail = findViewById(R.id.location_email);
        callButton = findViewById(R.id.call_button);
        emailButton = findViewById(R.id.email_button);
        getRideFab = findViewById(R.id.get_ride_fab);
        favoriteIcon = findViewById(R.id.favorite_icon);
    }
    
    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
            getSupportActionBar().setTitle("");
        }
        
        toolbar.setNavigationOnClickListener(v -> onBackPressed());
    }
    
    private void populateLocationData() {
        locationName.setText(location.getName());
        locationType.setText(capitalizeFirst(location.getType()));
        locationDescription.setText(location.getDescription());
        locationHours.setText(location.getOpeningHours());
        locationPhone.setText(location.getPhone());
        locationEmail.setText(location.getEmail());
        
        // Rating
        if (location.getRating() > 0) {
            locationRating.setText(String.format("%.1f ★ (%d reviews)", 
                location.getRating(), location.getReviewCount()));
            locationRating.setVisibility(View.VISIBLE);
        } else {
            locationRating.setVisibility(View.GONE);
        }
        
        // Image
        if (location.getImage() != null && !location.getImage().isEmpty()) {
            Glide.with(this)
                .load("file:///android_asset/images/" + location.getImage())
                .placeholder(R.drawable.placeholder_location)
                .error(R.drawable.placeholder_location)
                .centerCrop()
                .into(locationImage);
        } else {
            locationImage.setImageResource(R.drawable.placeholder_location);
        }
        
        // Favorite icon
        updateFavoriteIcon();
    }
    
    private void setupClickListeners() {
        callButton.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + location.getPhone()));
            startActivity(intent);
        });
        
        emailButton.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:" + location.getEmail()));
            intent.putExtra(Intent.EXTRA_SUBJECT, "Inquiry about " + location.getName());
            startActivity(intent);
        });
        
        getRideFab.setOnClickListener(v -> {
            if (getParent() instanceof MainActivity) {
                ((MainActivity) getParent()).navigateToRideWithDestination(
                    location.getLatitude(), 
                    location.getLongitude(), 
                    location.getName()
                );
            } else {
                Intent intent = new Intent(this, MainActivity.class);
                intent.putExtra("navigate_to_ride", true);
                intent.putExtra("destination_lat", location.getLatitude());
                intent.putExtra("destination_lng", location.getLongitude());
                intent.putExtra("destination_name", location.getName());
                startActivity(intent);
            }
            finish();
        });
        
        favoriteIcon.setOnClickListener(v -> {
            location.setFavorite(!location.isFavorite());
            updateFavoriteIcon();
            // Here you would typically save to preferences or database
        });
    }
    
    private void updateFavoriteIcon() {
        favoriteIcon.setImageResource(location.isFavorite() ? 
            R.drawable.ic_favorite_filled : R.drawable.ic_favorite_outline);
    }
    
    private String capitalizeFirst(String text) {
        if (text == null || text.isEmpty()) return text;
        return text.substring(0, 1).toUpperCase() + text.substring(1).toLowerCase();
    }
}