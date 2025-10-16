package com.example.pz22;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        Button btnRecipes = view.findViewById(R.id.btnRecipes);
        Button btnCategories = view.findViewById(R.id.btnCategories);
        Button btnFavorites = view.findViewById(R.id.btnFavorites);

        btnRecipes.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new RecipesFragment())
                    .addToBackStack(null)
                    .commit();
        });

        btnCategories.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new CategoriesFragment())
                    .addToBackStack(null)
                    .commit();
        });

        btnFavorites.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new FavoritesFragment())
                    .addToBackStack(null)
                    .commit();
        });

        return view;
    }
}