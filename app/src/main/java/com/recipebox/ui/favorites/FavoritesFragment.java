package com.recipebox.ui.favorites;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.recipebox.R;
import com.recipebox.adapter.FavoritesAdapter;
import com.recipebox.database.MealEntity;
import com.recipebox.viewmodel.FavoritesViewModel;

public class FavoritesFragment extends Fragment {

    private FavoritesViewModel viewModel;
    private FavoritesAdapter adapter;
    private TextView tvEmpty;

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

        tvEmpty = view.findViewById(R.id.tvEmpty);
        RecyclerView rvFavorites = view.findViewById(R.id.rvFavorites);
        rvFavorites.setLayoutManager(new GridLayoutManager(getContext(), 2));

        viewModel = new ViewModelProvider(this).get(FavoritesViewModel.class);

        adapter = new FavoritesAdapter(null,
                meal -> {
                    Bundle bundle = new Bundle();
                    bundle.putString("mealId", meal.getId());
                    Navigation.findNavController(requireView())
                            .navigate(R.id.action_favoritesFragment_to_detailFragment, bundle);
                },
                meal -> {
                    new androidx.appcompat.app.AlertDialog.Builder(requireContext())
                            .setTitle("Törlés")
                            .setMessage("Biztosan törölni szeretnéd a kedvencek közül?")
                            .setPositiveButton("Igen", (dialog, which) -> viewModel.deleteFavorite(meal))
                            .setNegativeButton("Mégse", null)
                            .show();
                }
        );
        rvFavorites.setAdapter(adapter);

        viewModel.getAllFavorites().observe(getViewLifecycleOwner(), favorites -> {
            if (favorites == null || favorites.isEmpty()) {
                tvEmpty.setVisibility(View.VISIBLE);
                rvFavorites.setVisibility(View.GONE);
            } else {
                tvEmpty.setVisibility(View.GONE);
                rvFavorites.setVisibility(View.VISIBLE);
                adapter.setMeals(favorites);
            }
        });
    }
}