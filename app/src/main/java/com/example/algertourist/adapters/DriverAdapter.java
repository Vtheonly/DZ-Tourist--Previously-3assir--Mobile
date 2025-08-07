package com.example.algertourist.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.algertourist.R;
import com.example.algertourist.models.Driver;
import java.util.List;

public class DriverAdapter extends RecyclerView.Adapter<DriverAdapter.DriverViewHolder> {
    
    private List<Driver> drivers;
    private OnDriverClickListener listener;
    
    public interface OnDriverClickListener {
        void onDriverClick(Driver driver);
    }
    
    public DriverAdapter(List<Driver> drivers, OnDriverClickListener listener) {
        this.drivers = drivers;
        this.listener = listener;
    }
    
    @NonNull
    @Override
    public DriverViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_driver_card, parent, false);
        return new DriverViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull DriverViewHolder holder, int position) {
        Driver driver = drivers.get(position);
        holder.bind(driver);
    }
    
    @Override
    public int getItemCount() {
        return drivers.size();
    }
    
    class DriverViewHolder extends RecyclerView.ViewHolder {
        private ImageView driverImage;
        private TextView driverName;
        private TextView carInfo;
        private TextView driverRating;
        private TextView driverDistance;
        private TextView driverEta;
        private TextView rideType;
        
        public DriverViewHolder(@NonNull View itemView) {
            super(itemView);
            driverImage = itemView.findViewById(R.id.driver_image);
            driverName = itemView.findViewById(R.id.driver_name);
            carInfo = itemView.findViewById(R.id.car_info);
            driverRating = itemView.findViewById(R.id.driver_rating);
            driverDistance = itemView.findViewById(R.id.driver_distance);
            driverEta = itemView.findViewById(R.id.driver_eta);
            rideType = itemView.findViewById(R.id.ride_type);
            
            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onDriverClick(drivers.get(position));
                }
            });
        }
        
        public void bind(Driver driver) {
            driverName.setText(driver.getName());
            carInfo.setText(String.format("%s %s", driver.getCarModel(), driver.getCarYear()));
            driverRating.setText(String.format("%.1f ★ (%d)", driver.getRating(), driver.getReviewCount()));
            driverDistance.setText(driver.getDistance());
            driverEta.setText(String.format("ETA: %s", driver.getEta()));
            rideType.setText(capitalizeFirst(driver.getRideType()));
            
            // Set driver image placeholder based on ride type
            int imageRes = R.drawable.ic_driver_standard;
            switch (driver.getRideType()) {
                case "comfort":
                    imageRes = R.drawable.ic_driver_comfort;
                    break;
                case "premium":
                    imageRes = R.drawable.ic_driver_premium;
                    break;
            }
            driverImage.setImageResource(imageRes);
        }
        
        private String capitalizeFirst(String text) {
            if (text == null || text.isEmpty()) return text;
            return text.substring(0, 1).toUpperCase() + text.substring(1).toLowerCase();
        }
    }
}