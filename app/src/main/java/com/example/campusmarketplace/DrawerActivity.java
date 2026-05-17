package com.example.campusmarketplace;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.FrameLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.example.campusmarketplace.fragments.UserProfileFragment;
import com.example.campusmarketplace.fragments.WeatherFragment;
import com.google.android.material.navigation.NavigationView;

import org.json.JSONException;
import org.json.JSONObject;

public class DrawerActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    FrameLayout frameLayout;
    DrawerLayout drawerLayout;
    NavigationView navigationView;
    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_drawer);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        init();
    }

    private void init() {
        drawerLayout = findViewById(R.id.main);
        frameLayout = findViewById(R.id.fragmentHolder);
        navigationView = findViewById(R.id.nav_view);
        toolbar = findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);
        navigationView.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                toolbar,
                R.string.nav_drawer_open,
                R.string.nav_drawer_close
        );

        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        paint(new UserProfileFragment(), "Profile");
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
        int id = menuItem.getItemId();

        if (id == R.id.nav_profile) {
            paint(new UserProfileFragment(), "Profile");
        } else if (id == R.id.nav_weather) {
            paint(new WeatherFragment(), "Weather");
        } else {
            SharedPreferences sharedPreferences = getSharedPreferences("campus_marketplace", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();

            editor.clear();
            editor.commit();
            Toast.makeText(this, "Logout Successful", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(this, SigninActivity.class);
            startActivity(intent);
            finish();
        }

        drawerLayout.closeDrawer(GravityCompat.START);

        return true;
    }

    private void paint(Fragment fragment, String title) {
        toolbar.setTitle(title);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentHolder, fragment)
                .commit();
    }

    private void parsing() {
        String jsonString = "{ \"id\": 1, \"fullname\": \"Umar\", \"email\": \"umar@example.com\" }";

        try {
            JSONObject jsonObject = new JSONObject(jsonString);

            int id = jsonObject.getInt("id");
            String name = jsonObject.getString("fullname");
            String email = jsonObject.getString("email");

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}