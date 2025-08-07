package com.example.algertourist.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;
import com.example.algertourist.R;
import com.example.algertourist.adapters.DriverAdapter;
import com.example.algertourist.models.Driver;
import java.util.ArrayList;
import java.util.List;

public class RideFragment extends Fragment {
    
    private TextInputEditText pickupEditText;
    private TextInputEditText destinationEditText;
    private ChipGroup rideTypeChips;
    private MaterialButton bookRideButton;
    private RecyclerView driversRecyclerView;
    private DriverAdapter driverAdapter;
    private List<Driver> availableDrivers;
    private String selectedRideType = "standard";
    
    // For navigation from location detail
    private double destinationLat = 0;
    private double destinationLng = 0;
    private String destinationName = "";
    
    public static RideFragment newInstance(double lat, double lng, String locationName) {
        RideFragment fragment = new RideFragment();
        Bundle args = new Bundle();
        args.putDouble("destination_lat", lat);
        args.putDouble("destination_lng", lng);
        args.putString("destination_name", locationName);
        fragment.setArguments(args);
        return fragment;
    }
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_ride, container, false);
        
        // Get arguments if coming from location detail
        if (getArguments() != null) {
            destinationLat = getArguments().getDouble("destination_lat", 0);
            destinationLng = getArguments().getDouble("destination_lng", 0);
            destinationName = getArguments().getString("destination_name", "");
        }
        
        initializeViews(view);
        setupRideTypeChips();
        setupRecyclerView();
        loadAvailableDrivers();
        setupClickListeners();
        
        // Pre-fill destination if coming from location
        if (!destinationName.isEmpty()) {
            destinationEditText.setText(destinationName);
        }
        
        return view;
    }
    
    private void initializeViews(View view) {
        pickupEditText = view.findViewById(R.id.pickup_edit_text);
        destinationEditText = view.findViewById(R.id.destination_edit_text);
        rideTypeChips = view.findViewById(R.id.ride_type_chips);
        bookRideButton = view.findViewById(R.id.book_ride_button);
        driversRecyclerView = view.findViewById(R.id.drivers_recycler_view);
    }
    
    private void setupRideTypeChips() {
        String[] rideTypes = {"standard", "comfort", "premium"};
        String[] rideLabels = {
            getString(R.string.standard_ride),
            getString(R.string.comfort_ride),
            getString(R.string.premium_ride)
        };
        
        for (int i = 0; i < rideTypes.length; i++) {
            Chip chip = new Chip(getContext());
            chip.setText(rideLabels[i]);
            chip.setTag(rideTypes[i]);
            chip.setCheckable(true);
            
            if (i == 0) {
                chip.setChecked(true);
            }
            
            chip.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) {
                    selectedRideType = (String) buttonView.getTag();
                    uncheckOtherChips(buttonView);
                    filterDriversByRideType();
                }
            });
            
            rideTypeChips.addView(chip);
        }
    }
    
    private void uncheckOtherChips(View checkedChip) {
        for (int i = 0; i < rideTypeChips.getChildCount(); i++) {
            Chip chip = (Chip) rideTypeChips.getChildAt(i);
            if (chip != checkedChip) {
                chip.setChecked(false);
            }
        }
    }
    
    private void setupRecyclerView() {
        driversRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        availableDrivers = new ArrayList<>();
        driverAdapter = new DriverAdapter(availableDrivers, this::onDriverSelected);
        driversRecyclerView.setAdapter(driverAdapter);
    }
    
    private void loadAvailableDrivers() {
        // Mock data - in real app, this would come from Firebase
        List<Driver> allDrivers = new ArrayList<>();
        
        // Standard drivers
        Driver driver1 = new Driver("1", "Ahmed Benali", "Toyota Corolla", "2020", 4.8f, 156, "2.3 km", "5 min");
        driver1.setRideType("standard");
        driver1.setLatitude(36.7500);
        driver1.setLongitude(3.0600);
        allDrivers.add(driver1);
        
        Driver driver2 = new Driver("2", "Fatima Khelifi", "Hyundai Accent", "2021", 4.9f, 203, "1.8 km", "4 min");
        driver2.setRideType("standard");
        driver2.setLatitude(36.7600);
        driver2.setLongitude(3.0500);
        allDrivers.add(driver2);
        
        // Comfort drivers
        Driver driver3 = new Driver("3", "Omar Messaoudi", "Renault Symbol", "2019", 4.7f, 89, "3.1 km", "7 min");
        driver3.setRideType("comfort");
        driver3.setLatitude(36.7400);
        driver3.setLongitude(3.0700);
        allDrivers.add(driver3);
        
        Driver driver4 = new Driver("4", "Amina Boudiaf", "Volkswagen Polo", "2022", 4.6f, 124, "2.8 km", "6 min");
        driver4.setRideType("comfort");
        driver4.setLatitude(36.7350);
        driver4.setLongitude(3.0650);
        allDrivers.add(driver4);
        
        // Premium drivers
        Driver driver5 = new Driver("5", "Karim Hadj", "Mercedes C-Class", "2021", 4.9f, 78, "4.2 km", "8 min");
        driver5.setRideType("premium");
        driver5.setLatitude(36.7300);
        driver5.setLongitude(3.0800);
        allDrivers.add(driver5);
        
        // Filter by selected ride type
        availableDrivers.clear();
        for (Driver driver : allDrivers) {
            if (driver.getRideType().equals(selectedRideType)) {
                availableDrivers.add(driver);
            }
        }
        
        driverAdapter.notifyDataSetChanged();
    }
    
    private void filterDriversByRideType() {
        loadAvailableDrivers(); // Reload with current filter
    }
    
    private void setupClickListeners() {
        bookRideButton.setOnClickListener(v -> {
            String pickup = pickupEditText.getText().toString().trim();
            String destination = destinationEditText.getText().toString().trim();
            
            if (pickup.isEmpty() || destination.isEmpty()) {
                Toast.makeText(getContext(), "Please enter both pickup and destination", Toast.LENGTH_SHORT).show();
                return;
            }
            
            bookRide(pickup, destination);
        });
    }
    
    private void bookRide(String pickup, String destination) {
        // In real app, this would integrate with Firebase and payment system
        String message = String.format("Ride booked successfully!\nFrom: %s\nTo: %s\nType: %s", 
            pickup, destination, selectedRideType);
        Toast.makeText(getContext(), message, Toast.LENGTH_LONG).show();
        
        // Clear the form
        pickupEditText.setText("");
        if (destinationName.isEmpty()) { // Don't clear if pre-filled from location
            destinationEditText.setText("");
        }
    }
    
    private void onDriverSelected(Driver driver) {
        Toast.makeText(getContext(), "Selected driver: " + driver.getName(), Toast.LENGTH_SHORT).show();
        // Handle driver selection logic - could open booking confirmation dialog
    }
}