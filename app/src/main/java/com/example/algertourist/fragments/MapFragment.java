package com.example.algertourist.fragments;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.algertourist.R;
import com.example.algertourist.models.Location;
import com.example.algertourist.models.Driver;
import com.example.algertourist.utils.DataLoader;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import java.util.List;

public class MapFragment extends Fragment {
    
    private MapView mapView;
    private FloatingActionButton myLocationFab;
    private static final GeoPoint ALGIERS_CENTER = new GeoPoint(36.7538, 3.0588);
    private static final int LOCATION_PERMISSION_REQUEST = 1001;
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_map, container, false);
        
        // Initialize osmdroid configuration
        Configuration.getInstance().setUserAgentValue(getContext().getPackageName());
        
        initializeViews(view);
        initializeMap();
        setupMapMarkers();
        setupClickListeners();
        
        return view;
    }
    
    private void initializeViews(View view) {
        mapView = view.findViewById(R.id.map_view);
        myLocationFab = view.findViewById(R.id.my_location_fab);
    }
    
    private void initializeMap() {
        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setMultiTouchControls(true);
        mapView.setBuiltInZoomControls(true);
        
        // Set initial position and zoom
        mapView.getController().setZoom(13.0);
        mapView.getController().setCenter(ALGIERS_CENTER);
    }
    
    private void setupMapMarkers() {
        // Add location markers
        List<Location> locations = DataLoader.loadAlgiersLocations(getContext());
        for (Location location : locations) {
            addLocationMarker(
                new GeoPoint(location.getLatitude(), location.getLongitude()),
                location.getName(),
                location.getType(),
                location
            );
        }
        
        // Add driver markers (mock data)
        addDriverMarker(new GeoPoint(36.7500, 3.0600), "Ahmed B.", true, "standard");
        addDriverMarker(new GeoPoint(36.7600, 3.0500), "Fatima K.", true, "comfort");
        addDriverMarker(new GeoPoint(36.7400, 3.0700), "Omar M.", false, "premium");
        addDriverMarker(new GeoPoint(36.7350, 3.0650), "Amina B.", true, "comfort");
        addDriverMarker(new GeoPoint(36.7300, 3.0800), "Karim H.", true, "premium");
    }
    
    private void addLocationMarker(GeoPoint point, String title, String type, Location location) {
        Marker marker = new Marker(mapView);
        marker.setPosition(point);
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        marker.setTitle(title);
        marker.setSubDescription(capitalizeFirst(type));
        
        // Set different icons based on location type
        int iconRes = getLocationIcon(type);
        marker.setIcon(getResources().getDrawable(iconRes, null));
        
        marker.setOnMarkerClickListener((clickedMarker, mapView) -> {
            Toast.makeText(getContext(), title + " - " + type, Toast.LENGTH_SHORT).show();
            return true;
        });
        
        mapView.getOverlays().add(marker);
    }
    
    private void addDriverMarker(GeoPoint point, String driverName, boolean isAvailable, String rideType) {
        Marker marker = new Marker(mapView);
        marker.setPosition(point);
        marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        marker.setTitle(driverName);
        marker.setSubDescription(isAvailable ? "Available - " + capitalizeFirst(rideType) : "Busy");
        
        // Set different icons based on availability and ride type
        int iconRes = getDriverIcon(isAvailable, rideType);
        marker.setIcon(getResources().getDrawable(iconRes, null));
        
        marker.setOnMarkerClickListener((clickedMarker, mapView) -> {
            String status = isAvailable ? "Available" : "Busy";
            Toast.makeText(getContext(), driverName + " - " + status, Toast.LENGTH_SHORT).show();
            return true;
        });
        
        mapView.getOverlays().add(marker);
    }
    
    private int getLocationIcon(String type) {
        switch (type.toLowerCase()) {
            case "monument":
                return R.drawable.ic_monument_marker;
            case "restaurant":
                return R.drawable.ic_restaurant_marker;
            case "hotel":
                return R.drawable.ic_hotel_marker;
            case "park":
                return R.drawable.ic_park_marker;
            case "museum":
                return R.drawable.ic_museum_marker;
            default:
                return R.drawable.ic_location_marker;
        }
    }
    
    private int getDriverIcon(boolean isAvailable, String rideType) {
        if (!isAvailable) {
            // Fallback to a standard driver marker if a busy-specific drawable is not available
            return R.drawable.ic_driver_standard_marker;
        }
        
        switch (rideType.toLowerCase()) {
            case "comfort":
                return R.drawable.ic_driver_comfort_marker;
            case "premium":
                // Fallback to existing premium icon if premium marker drawable is not available
                return R.drawable.ic_driver_premium;
            default:
                return R.drawable.ic_driver_standard_marker;
        }
    }
    
    private void setupClickListeners() {
        myLocationFab.setOnClickListener(v -> {
            if (checkLocationPermission()) {
                // Center map on user location
                mapView.getController().setCenter(ALGIERS_CENTER);
                mapView.getController().setZoom(15.0);
                Toast.makeText(getContext(), "Centered on your location", Toast.LENGTH_SHORT).show();
            } else {
                requestLocationPermission();
            }
        });
    }
    
    private boolean checkLocationPermission() {
        return ActivityCompat.checkSelfPermission(getContext(), Manifest.permission.ACCESS_FINE_LOCATION) 
            == PackageManager.PERMISSION_GRANTED;
    }
    
    private void requestLocationPermission() {
        requestPermissions(
            new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
            LOCATION_PERMISSION_REQUEST
        );
    }
    
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(getContext(), "Location permission granted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Location permission required for this feature", Toast.LENGTH_LONG).show();
            }
        }
    }
    
    private String capitalizeFirst(String text) {
        if (text == null || text.isEmpty()) return text;
        return text.substring(0, 1).toUpperCase() + text.substring(1).toLowerCase();
    }
    
    @Override
    public void onResume() {
        super.onResume();
        if (mapView != null) {
            mapView.onResume();
        }
    }
    
    @Override
    public void onPause() {
        super.onPause();
        if (mapView != null) {
            mapView.onPause();
        }
    }
    
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (mapView != null) {
            mapView.onDetach();
        }
    }
}
