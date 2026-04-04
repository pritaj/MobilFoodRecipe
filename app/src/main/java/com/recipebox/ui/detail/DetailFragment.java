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
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.recipebox.R;
import com.recipebox.database.MealEntity;
import com.recipebox.network.Meal;
import com.recipebox.viewmodel.DetailViewModel;

public class DetailFragment extends Fragment {

    private DetailViewModel viewModel;
    private Meal currentMeal;
    private boolean isFavorite = false;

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
        FloatingActionButton fabFavorite = view.findViewById(R.id.fabFavorite);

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

                String ingredients = "";
                if (currentMeal.getIngredient1() != null && !currentMeal.getIngredient1().isEmpty())
                    ingredients += "• " + currentMeal.getIngredient1() + "\n";
                if (currentMeal.getIngredient2() != null && !currentMeal.getIngredient2().isEmpty())
                    ingredients += "• " + currentMeal.getIngredient2() + "\n";
                if (currentMeal.getIngredient3() != null && !currentMeal.getIngredient3().isEmpty())
                    ingredients += "• " + currentMeal.getIngredient3() + "\n";
                if (currentMeal.getIngredient4() != null && !currentMeal.getIngredient4().isEmpty())
                    ingredients += "• " + currentMeal.getIngredient4() + "\n";
                if (currentMeal.getIngredient5() != null && !currentMeal.getIngredient5().isEmpty())
                    ingredients += "• " + currentMeal.getIngredient5() + "\n";
                tvIngredientsList.setText(ingredients);

                viewModel.getAllFavorites().observe(getViewLifecycleOwner(), favorites -> {
                    isFavorite = favorites.stream()
                            .anyMatch(f -> f.getId().equals(currentMeal.getId()));
                    fabFavorite.setImageResource(isFavorite ?
                            android.R.drawable.btn_star_big_on :
                            android.R.drawable.btn_star_big_off);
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
                if (isFavorite) {
                    viewModel.deleteFavorite(entity);
                } else {
                    viewModel.insertFavorite(entity);
                }
            }
        });
    }
}