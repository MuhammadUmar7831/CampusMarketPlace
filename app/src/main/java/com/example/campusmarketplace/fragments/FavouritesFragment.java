package com.example.campusmarketplace.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import com.example.campusmarketplace.R;
import com.example.campusmarketplace.db.Database;

import java.util.ArrayList;

public class FavouritesFragment extends Fragment {

    ListView listView;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_favourites, container, false);

        listView = view.findViewById(R.id.listView);

        Database database = new Database(getContext());

        ArrayList<String> favourites = database.getFavourites();

        ArrayAdapter adapter = new ArrayAdapter<>(
                getContext(),
                android.R.layout.simple_list_item_1,
                favourites
        );

        listView.setAdapter(adapter);


        listView.setOnItemClickListener((parent, _view, position, id) -> {
            Toast.makeText(getContext(), favourites.get(position), Toast.LENGTH_SHORT).show();
        });

        // Inflate the layout for this fragment
        return view;
    }
}