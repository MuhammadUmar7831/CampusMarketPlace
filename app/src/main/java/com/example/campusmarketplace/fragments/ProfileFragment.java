package com.example.campusmarketplace.fragments;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;

import com.example.campusmarketplace.DrawerActivity;
import com.example.campusmarketplace.R;
import com.google.android.material.navigation.NavigationView;

public class ProfileFragment extends Fragment {

    Button btnOpenDrawer;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        init(view);

        // Inflate the layout for this fragment
        return view;
    }

    private void init(View view) {
        btnOpenDrawer = view.findViewById(R.id.btnOpenDrawer);

        btnOpenDrawer.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), DrawerActivity.class);
            startActivity(intent);
        });
    }

}