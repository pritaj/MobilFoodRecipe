package com.recipebox.ui.meals;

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
import com.recipebox.adapter.MealAdapter;
import com.recipebox.network.Meal;
import com.recipebox.viewmodel.MealsViewModel;

public class MealsFragment extends Fragment {

    private MealsViewModel viewModel;
    private MealAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_meals, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView tvCategoryTitle = view.findViewById(R.id.tvCategoryTitle);
        RecyclerView rvMeals = view.findViewById(R.id.rvMeals);
        rvMeals.setLayoutManager(new GridLayoutManager(getContext(), 2));

        adapter = new MealAdapter(null, this::onMealClick);
        rvMeals.setAdapter(adapter);

        String categoryName = getArguments() != null ?
                getArguments().getString("categoryName") : "";
        tvCategoryTitle.setText(categoryName);

        viewModel = new ViewModelProvider(this).get(MealsViewModel.class);
        viewModel.getMealsByCategory(categoryName).observe(getViewLifecycleOwner(), response -> {
            if (response != null && response.getMeals() != null) {
                adapter.setMeals(response.getMeals());
            }
        });
    }

    private void onMealClick(Meal meal) {
        Bundle bundle = new Bundle();
        bundle.putString("mealId", meal.getId());
        Navigation.findNavController(requireView())
                .navigate(R.id.action_mealsFragment_to_detailFragment, bundle);
    }
}