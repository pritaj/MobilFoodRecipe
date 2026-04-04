package com.recipebox.ui.detail;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.Glide;
import com.recipebox.R;
import com.recipebox.database.AppDatabase;
import com.recipebox.database.MealEntity;
import com.recipebox.network.Meal;
import com.recipebox.viewmodel.DetailViewModel;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DetailFragment extends Fragment {

    private DetailViewModel viewModel;
    private Meal currentMeal;
    private boolean isFavorite = false;
    private android.widget.ImageButton fabFavorite;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ImageView ivMealImage = view.findViewById(R.id.ivMealImage);
        TextView tvMealName = view.findViewById(R.id.tvMealName);
        TextView tvIngredientsList = view.findViewById(R.id.tvIngredientsList);
        TextView tvInstructionsText = view.findViewById(R.id.tvInstructionsText);
        fabFavorite = view.findViewById(R.id.fabFavorite);
        fabFavorite.setImageResource(android.R.drawable.btn_star_big_off);

        viewModel = new ViewModelProvider(this).get(DetailViewModel.class);

        String mealId = getArguments() != null ? getArguments().getString("mealId") : null;
        if (mealId != null) {
            viewModel.getMealById(mealId);
        }

        viewModel.mealDetail.observe(getViewLifecycleOwner(), response -> {
            if (response != null && response.getMeals() != null) {
                currentMeal = response.getMeals().get(0);
                tvMealName.setText(currentMeal.getName());
                tvInstructionsText.setText(currentMeal.getInstructions());
                Glide.with(this).load(currentMeal.getThumbnail()).into(ivMealImage);

                String[] ingredientList = {
                        currentMeal.getIngredient1(), currentMeal.getIngredient2(),
                        currentMeal.getIngredient3(), currentMeal.getIngredient4(),
                        currentMeal.getIngredient5(), currentMeal.getIngredient6(),
                        currentMeal.getIngredient7(), currentMeal.getIngredient8(),
                        currentMeal.getIngredient9(), currentMeal.getIngredient10(),
                        currentMeal.getIngredient11(), currentMeal.getIngredient12(),
                        currentMeal.getIngredient13(), currentMeal.getIngredient14(),
                        currentMeal.getIngredient15(), currentMeal.getIngredient16(),
                        currentMeal.getIngredient17(), currentMeal.getIngredient18(),
                        currentMeal.getIngredient19(), currentMeal.getIngredient20()
                };

                StringBuilder ingredients = new StringBuilder();
                for (String ingredient : ingredientList) {
                    if (ingredient != null && !ingredient.isEmpty()) {
                        ingredients.append("• ").append(ingredient).append("\n");
                    }
                }
                tvIngredientsList.setText(ingredients.toString());

                // Ellenőrizzük az adatbázisban hogy kedvenc-e
                executor.execute(() -> {
                    String currentId = currentMeal.getId();
                    android.util.Log.d("FAVORITE_CHECK", "Checking ID: " + currentId);
                    MealEntity existing = AppDatabase.getInstance(requireContext())
                            .mealDao().getFavoriteById(currentId);
                    android.util.Log.d("FAVORITE_CHECK", "Found: " + (existing != null ? existing.getName() : "null"));
                    requireActivity().runOnUiThread(() -> {
                        isFavorite = existing != null;
                        fabFavorite.setImageResource(isFavorite ?
                                android.R.drawable.btn_star_big_on :
                                android.R.drawable.btn_star_big_off);
                    });
                });
            }
        });

        fabFavorite.setOnClickListener(v -> {
            if (currentMeal != null) {
                MealEntity entity = new MealEntity(
                        currentMeal.getId(),
                        currentMeal.getName(),
                        currentMeal.getThumbnail()
                );
                executor.execute(() -> {
                    if (isFavorite) {
                        AppDatabase.getInstance(requireContext()).mealDao().delete(entity);
                    } else {
                        AppDatabase.getInstance(requireContext()).mealDao().insert(entity);
                    }
                    requireActivity().runOnUiThread(() -> {
                        isFavorite = !isFavorite;
                        fabFavorite.setImageResource(isFavorite ?
                                android.R.drawable.btn_star_big_on :
                                android.R.drawable.btn_star_big_off);
                    });
                });
            }
        });
    }
}