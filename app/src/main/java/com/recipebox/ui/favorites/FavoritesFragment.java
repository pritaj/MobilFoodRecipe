package com.recipebox.ui.favorites;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.recipebox.R;
import com.recipebox.adapter.FavoritesAdapter;
import com.recipebox.viewmodel.FavoritesViewModel;

public class FavoritesFragment extends Fragment {

    private FavoritesViewModel viewModel;
    private FavoritesAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_favorites, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView rvFavorites = view.findViewById(R.id.rvFavorites);
        rvFavorites.setLayoutManager(new GridLayoutManager(getContext(), 2));

        adapter = new FavoritesAdapter(null, meal -> {
            Bundle bundle = new Bundle();
            bundle.putString("mealId", meal.getId());
            Navigation.findNavController(requireView())
                    .navigate(R.id.action_favoritesFragment_to_detailFragment, bundle);
        });
        rvFavorites.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(FavoritesViewModel.class);
        viewModel.getAllFavorites().observe(getViewLifecycleOwner(), favorites -> {
            if (favorites != null) {
                adapter.setMeals(favorites);
            }
        });
    }
}