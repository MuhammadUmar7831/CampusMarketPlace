package com.example.campusmarketplace;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.campusmarketplace.db.Database;
import com.example.campusmarketplace.models.Product;

public class ProductDetailActivity extends AppCompatActivity {
    Product product;
    TextView tvProductTitle, tvProductDescription, tvProductPrice;
    Button btnFavourite;
    ImageView ivProductImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_product_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent intent = getIntent();
        String title = intent.getStringExtra("title");
        String description = intent.getStringExtra("description");
        Float price = intent.getFloatExtra("price", new Float(0.0));

        product = new Product(title, description, price, "");

        tvProductTitle = findViewById(R.id.tvProductTitle);
        tvProductDescription = findViewById(R.id.tvProductDescription);
        tvProductPrice = findViewById(R.id.tvProductPrice);
        ivProductImage = findViewById(R.id.ivProductImage);
        btnFavourite = findViewById(R.id.btnFavourite);

        tvProductTitle.setText(product.getTitle());
        tvProductDescription.setText(product.getDescription());
        tvProductPrice.setText(product.getPrice().toString());

        btnFavourite.setOnClickListener(v -> {
            Database database = new Database(this);
            database.addToFavourites(title);
            Toast.makeText(this, "Added to favourites", Toast.LENGTH_SHORT).show();
        });
    }
}