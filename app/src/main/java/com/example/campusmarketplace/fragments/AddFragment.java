package com.example.campusmarketplace.fragments;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.campusmarketplace.R;
import com.example.campusmarketplace.models.CODES;
import com.example.campusmarketplace.models.Product;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import org.jspecify.annotations.NonNull;

public class AddFragment extends Fragment {

    TextInputEditText etAddTitle, etAddPrice, etAddDescription;
    MaterialButton btnSubmitProduct;
    DatabaseReference mDatabase;
    MaterialCardView cardSelectImage;

    ActivityResultLauncher<Intent> cameraLauncher;
    ImageView ivSelectedProductImage;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        mDatabase = FirebaseDatabase.getInstance().getReference();
        View view = inflater.inflate(R.layout.fragment_add, container, false);

        init(view);

        return view;
    }

    private void init(View view) {
        hookAssign(view);
        assignListener();
    }

    private void hookAssign(View view) {
        etAddTitle = view.findViewById(R.id.etAddTitle);
        etAddPrice = view.findViewById(R.id.etAddPrice);
        etAddDescription = view.findViewById(R.id.etAddDescription);
        btnSubmitProduct = view.findViewById(R.id.btnSubmitProduct);
        ivSelectedProductImage = view.findViewById(R.id.ivSelectedProductImage);
        cardSelectImage = view.findViewById(R.id.cardSelectImage);

        cameraLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                (result) -> {
                    Bitmap bitmap = (Bitmap) result.getData().getExtras().get("data");
                    ivSelectedProductImage.setImageBitmap(bitmap);
                }
        );

        cardSelectImage.setOnClickListener(v -> {
            checkCameraPermission();
        });
    }

    private void assignListener() {
        btnSubmitProduct.setOnClickListener(v -> {
            try {

                String title, price, description;

                title = etAddTitle.getText().toString().trim();
                price = etAddPrice.getText().toString().trim();
                description = etAddDescription.getText().toString().trim();

                Float _price = Float.parseFloat(price);

                Product product = new Product(title, description, _price, "");

                String productId = mDatabase.child("products").push().getKey();

                if (productId != null) {
                    mDatabase.child("products").child(productId).setValue(product).addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            Toast.makeText(getContext(), "Product added", Toast.LENGTH_LONG).show();
                            if (getActivity() != null) {
                                ViewPager2 viewPager = getActivity().findViewById(R.id.viewPage2);

                                if (viewPager != null) {
                                    viewPager.setCurrentItem(0, true);
                                }
                            }
                        } else {
                            Toast.makeText(getContext(), "Failed to add product", Toast.LENGTH_LONG).show();
                        }
                    });
                }

            } catch (Exception e) {
                Toast.makeText(getContext(), "Failed to add product", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void openPhoneCamera() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        cameraLauncher.launch(intent);
    }

    private void checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(getContext(), Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            openPhoneCamera();
        } else {
            requestPermissions(
                    new String[]{Manifest.permission.CAMERA},
                    CODES.CAMERA_REQUEST_CODE
            );
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResult) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResult);

        if (requestCode == CODES.CAMERA_REQUEST_CODE) {
            if (grantResult.length > 0 && grantResult[0] == PackageManager.PERMISSION_GRANTED) {
                openPhoneCamera();
            } else {
                Toast.makeText(getContext(), "Please provide camera permission", Toast.LENGTH_SHORT).show();
            }
        }
    }
}