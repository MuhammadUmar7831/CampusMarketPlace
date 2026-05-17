package com.example.campusmarketplace;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class SplashActivity extends AppCompatActivity {

//    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        new Handler().postDelayed(this::redirect, 3000);
    }

    void redirect() {
        // if authenticated redirect to Main otherwise Signin
//        mAuth = FirebaseAuth.getInstance();
//        FirebaseUser currentUser = mAuth.getCurrentUser();

        SharedPreferences sharedPreferences = getSharedPreferences("campus_marketplace", MODE_PRIVATE);

        Boolean isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false);

        Class<?> redirectScreen;

        if (!isLoggedIn) {
            redirectScreen = SigninActivity.class;
        } else {
            redirectScreen = MainActivity.class;
        }

        Intent intent = new Intent(this, redirectScreen);
        startActivity(intent);
        finish();
    }
}