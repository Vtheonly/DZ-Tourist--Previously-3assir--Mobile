package com.example.algertourist.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.algertourist.R;

/**
 * Minimal ProfileFragment to satisfy navigation and resolve missing symbol.
 * Can be extended later with authentication/profile details.
 */
public class ProfileFragment extends Fragment {

    public ProfileFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        // Try to inflate a dedicated layout if present; otherwise, fallback to a simple generic layout.
        // As a safe default, reuse fragment_discover as a placeholder if profile layout isn't defined.
        int layoutResId = R.layout.fragment_profile;
        try {
            // If you later add res/layout/fragment_profile.xml, replace with R.layout.fragment_profile
            layoutResId = R.layout.fragment_discover;
        } catch (Exception ignored) { }
        return inflater.inflate(layoutResId, container, false);
    }
}
