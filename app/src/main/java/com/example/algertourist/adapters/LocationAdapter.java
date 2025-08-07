package com.example.algertourist.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.bumptech.glide.Glide;
import com.example.algertourist.R;
import com.example.algertourist.models.Location;
import java.util.List;

public class LocationAdapter extends RecyclerView.Adapter<LocationAdapter.LocationViewHolder> {
    
    private List<Location> locations;
    private OnLocationClickListener listener;
    
    public interface OnLocationClickListener {
        void onLocationClick(Location location, View sharedElement);
    }
    
    public LocationAdapter(List<Location> locations, OnLocationClickListener listener) {
        this.locations = locations;
        this.listener = listener;
    }
    
    @NonNull
    @Override
    public LocationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_location_card, parent, false);
        return new LocationViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull LocationViewHolder holder, int position) {
        Location location = locations.get(position);
        holder.bind(location);
    }
    
    @Override
    public int getItemCount() {
        return locations.size();
    }
    
    class LocationViewHolder extends RecyclerView.ViewHolder {
        private MaterialCardView cardView;
        private ImageView locationImage;
        private TextView locationName;
        private TextView locationType;
        private TextView locationRating;
        private ImageView favoriteIcon;
        
        public LocationViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = (MaterialCardView) itemView;
            locationImage = itemView.findViewById(R.id.location_image);
            locationName = itemView.findViewById(R.id.location_name);
            locationType = itemView.findViewById(R.id.location_type);
            locationRating = itemView.findViewById(R.id.location_rating);
            favoriteIcon = itemView.findViewById(R.id.favorite_icon);
            
            // Modern card styling applied via XML
            
            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onLocationClick(locations.get(position), cardView);
                }
            });
        }
        
        public void bind(Location location) {
            locationName.setText(location.getName());
            locationType.setText(capitalizeFirst(location.getType()));
            
            if (location.getRating() > 0) {
                locationRating.setText(String.format("%.1f ★", location.getRating()));
                locationRating.setVisibility(View.VISIBLE);
            } else {
                locationRating.setVisibility(View.GONE);
            }
            
            // Load image using Glide
            if (location.getImage() != null && !location.getImage().isEmpty()) {
                Glide.with(itemView.getContext())
                    .load("file:///android_asset/images/" + location.getImage())
                    .placeholder(R.drawable.placeholder_location)
                    .error(R.drawable.placeholder_location)
                    .centerCrop()
                    .into(locationImage);
            } else {
                locationImage.setImageResource(R.drawable.placeholder_location);
            }
            
            // Set favorite icon
            favoriteIcon.setImageResource(location.isFavorite() ? 
                R.drawable.ic_favorite_filled : R.drawable.ic_favorite_outline);
            
            favoriteIcon.setOnClickListener(v -> {
                location.setFavorite(!location.isFavorite());
                favoriteIcon.setImageResource(location.isFavorite() ? 
                    R.drawable.ic_favorite_filled : R.drawable.ic_favorite_outline);
            });
        }
        
        private String capitalizeFirst(String text) {
            if (text == null || text.isEmpty()) return text;
            return text.substring(0, 1).toUpperCase() + text.substring(1).toLowerCase();
        }
    }
}