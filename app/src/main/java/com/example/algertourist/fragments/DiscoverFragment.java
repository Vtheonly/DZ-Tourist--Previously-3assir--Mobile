package com.example.algertourist.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.text.Editable;
import android.text.TextWatcher;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;
import com.example.algertourist.R;
import com.example.algertourist.activities.LocationDetailActivity;
import com.example.algertourist.adapters.LocationAdapter;
import com.example.algertourist.models.Location;
import com.example.algertourist.utils.DataLoader;
import java.util.ArrayList;
import java.util.List;

public class DiscoverFragment extends Fragment {
    
    private RecyclerView recyclerView;
    private LocationAdapter adapter;
    private TextInputEditText searchEditText;
    private ChipGroup filterChips;
    private List<Location> allLocations;
    private List<Location> filteredLocations;
    private String selectedFilter = "all";
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_discover, container, false);
        
        initializeViews(view);
        setupRecyclerView();
        loadData();
        setupFilterChips();
        setupSearch();
        
        return view;
    }
    
    private void initializeViews(View view) {
        recyclerView = view.findViewById(R.id.locations_recycler_view);
        searchEditText = view.findViewById(R.id.search_edit_text);
        filterChips = view.findViewById(R.id.filter_chips);
    }
    
    private void setupRecyclerView() {
        GridLayoutManager layoutManager = new GridLayoutManager(getContext(), 2);
        recyclerView.setLayoutManager(layoutManager);
        filteredLocations = new ArrayList<>();
        adapter = new LocationAdapter(filteredLocations, this::onLocationClick);
        recyclerView.setAdapter(adapter);
    }
    
    private void setupFilterChips() {
        String[] filters = {"all", "monument", "restaurant", "hotel", "park", "museum"};
        String[] filterLabels = {
            getString(R.string.filter_all),
            getString(R.string.filter_monuments),
            getString(R.string.filter_restaurants),
            getString(R.string.filter_hotels),
            getString(R.string.filter_parks),
            getString(R.string.filter_museums)
        };
        
        for (int i = 0; i < filters.length; i++) {
            Chip chip = new Chip(getContext());
            chip.setText(filterLabels[i]);
            chip.setTag(filters[i]);
            chip.setCheckable(true);
            
            if (i == 0) {
                chip.setChecked(true);
            }
            
            chip.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) {
                    selectedFilter = (String) buttonView.getTag();
                    uncheckOtherChips(buttonView);
                    filterLocations();
                }
            });
            
            filterChips.addView(chip);
        }
    }
    
    private void uncheckOtherChips(View checkedChip) {
        for (int i = 0; i < filterChips.getChildCount(); i++) {
            Chip chip = (Chip) filterChips.getChildAt(i);
            if (chip != checkedChip) {
                chip.setChecked(false);
            }
        }
    }
    
    private void loadData() {
        allLocations = DataLoader.loadAlgiersLocations(getContext());
        filteredLocations.clear();
        filteredLocations.addAll(allLocations);
        adapter.notifyDataSetChanged();
    }
    
    private void setupSearch() {
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterLocations();
            }
            
            @Override
            public void afterTextChanged(Editable s) {}
        });
    }
    
    private void filterLocations() {
        String query = searchEditText.getText().toString().toLowerCase().trim();
        filteredLocations.clear();
        
        for (Location location : allLocations) {
            boolean matchesSearch = query.isEmpty() || 
                location.getName().toLowerCase().contains(query) ||
                location.getDescription().toLowerCase().contains(query);
            
            boolean matchesFilter = selectedFilter.equals("all") || 
                location.getType().toLowerCase().equals(selectedFilter);
            
            if (matchesSearch && matchesFilter) {
                filteredLocations.add(location);
            }
        }
        
        adapter.notifyDataSetChanged();
    }
    
    private void onLocationClick(Location location, View sharedElement) {
        Intent intent = new Intent(getContext(), LocationDetailActivity.class);
        intent.putExtra("location", location);
        startActivity(intent);
    }
}
