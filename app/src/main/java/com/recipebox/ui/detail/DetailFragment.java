package com.recipebox.ui.detail;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.recipebox.R;
import com.recipebox.database.AppDatabase;
import com.recipebox.database.MealEntity;
import com.recipebox.database.RatingEntity;
import com.recipebox.network.Meal;
import com.recipebox.viewmodel.DetailViewModel;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import android.content.Intent;

public class DetailFragment extends Fragment {

    private DetailViewModel viewModel;
    private Meal currentMeal;
    private boolean isFavorite = false;
    private android.widget.ImageButton fabFavorite;
    private RatingBar ratingBar;
    private TextView tvRatingValue;
    private CollapsingToolbarLayout collapsingToolbar;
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
        TextView tvIngredientsList = view.findViewById(R.id.tvIngredientsList);
        TextView tvInstructionsText = view.findViewById(R.id.tvInstructionsText);
        fabFavorite = view.findViewById(R.id.fabFavorite);
        android.widget.Button btnShare = view.findViewById(R.id.btnShare);
        btnShare.setOnClickListener(v -> {
            if (currentMeal != null) {
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_SUBJECT, currentMeal.getName() + " recept");
                shareIntent.putExtra(Intent.EXTRA_TEXT,
                        "🍽️ " + currentMeal.getName() + " recept a RecipeBox-ból!\n\n" +
                                "Megnézheted itt: https://www.themealdb.com/meal/" + currentMeal.getId());
                startActivity(Intent.createChooser(shareIntent, "Recept megosztása"));
            }
        });
        ratingBar = view.findViewById(R.id.ratingBar);
        tvRatingValue = view.findViewById(R.id.tvRatingValue);
        collapsingToolbar = view.findViewById(R.id.collapsingToolbar);

        // Cim szine feher
        collapsingToolbar.setExpandedTitleColor(android.graphics.Color.WHITE);
        collapsingToolbar.setCollapsedTitleTextColor(android.graphics.Color.WHITE);

        androidx.appcompat.widget.AppCompatButton btnYoutube = view.findViewById(R.id.btnYoutube);

        // Vissza gomb
        androidx.appcompat.widget.Toolbar toolbar = view.findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v ->
                Navigation.findNavController(requireView()).navigateUp()
        );

        fabFavorite.setImageResource(android.R.drawable.btn_star_big_off);

        viewModel = new ViewModelProvider(this).get(DetailViewModel.class);

        String mealId = getArguments() != null ? getArguments().getString("mealId") : null;
        if (mealId != null) {
            viewModel.getMealById(mealId);

            AppDatabase.getInstance(requireContext())
                    .ratingDao()
                    .getRatingByMealId(mealId)
                    .observe(getViewLifecycleOwner(), ratingEntity -> {
                        if (ratingEntity != null) {
                            ratingBar.setRating(ratingEntity.getRating());
                            updateRatingLabel(ratingEntity.getRating());
                        } else {
                            tvRatingValue.setText("Meg nem ertekeled");
                        }
                    });
        }

        viewModel.mealDetail.observe(getViewLifecycleOwner(), response -> {
            if (response != null && response.getMeals() != null) {
                currentMeal = response.getMeals().get(0);

                collapsingToolbar.setTitle(currentMeal.getName());
                Glide.with(this).load(currentMeal.getThumbnail()).into(ivMealImage);
                tvInstructionsText.setText(currentMeal.getInstructions());
                String youtubeUrl = currentMeal.getYoutubeUrl();
                if (youtubeUrl != null && !youtubeUrl.isEmpty()) {
                    btnYoutube.setVisibility(View.VISIBLE);
                    btnYoutube.setOnClickListener(v -> {
                        android.content.Intent intent = new android.content.Intent(
                                android.content.Intent.ACTION_VIEW,
                                android.net.Uri.parse(youtubeUrl)
                        );
                        startActivity(intent);
                    });
                }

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

                executor.execute(() -> {
                    MealEntity existing = AppDatabase.getInstance(requireContext())
                            .mealDao().getFavoriteById(currentMeal.getId());
                    requireActivity().runOnUiThread(() -> {
                        isFavorite = existing != null;
                        fabFavorite.setImageResource(isFavorite ?
                                android.R.drawable.btn_star_big_on :
                                android.R.drawable.btn_star_big_off);
                    });
                });
            }
        });

        ratingBar.setOnRatingBarChangeListener((bar, rating, fromUser) -> {
            if (fromUser && currentMeal != null) {
                updateRatingLabel(rating);
                executor.execute(() -> {
                    RatingEntity entity = new RatingEntity(currentMeal.getId(), rating);
                    AppDatabase.getInstance(requireContext()).ratingDao().insertOrUpdate(entity);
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

    private void updateRatingLabel(float rating) {
        String[] labels = {"", "Gyenge", "Elmegy", "Jo", "Nagyon jo", "Kivalo!"};
        int index = (int) rating;
        if (index >= 1 && index <= 5) {
            tvRatingValue.setText(labels[index] + " (" + index + "/5)");
        }
    }
}