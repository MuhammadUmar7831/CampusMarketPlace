package com.example.campusmarketplace.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.campusmarketplace.fragments.AddFragment;
import com.example.campusmarketplace.fragments.FavouritesFragment;
import com.example.campusmarketplace.fragments.HomeFragment;
import com.example.campusmarketplace.fragments.ProfileFragment;

public class MyViewPagerAdapter extends FragmentStateAdapter {

    public MyViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @Override
    @NonNull
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new HomeFragment();
            case 1:
                return new FavouritesFragment();
            case 2:
                return new AddFragment();
            default:
                return new ProfileFragment();
        }
    }

    public int getItemCount() {
        return 4;
    }
}
