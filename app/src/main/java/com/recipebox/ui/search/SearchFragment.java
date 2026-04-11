package com.recipebox.ui.search;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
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
import com.recipebox.viewmodel.SearchViewModel;

public class SearchFragment extends Fragment {

    private SearchViewModel viewModel;
    private MealAdapter adapter;
    private TextView tvSearchHint;
    private TextView tvNoResults;
    private RecyclerView rvSearchResults;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_search, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        rvSearchResults = view.findViewById(R.id.rvSearchResults);
        tvSearchHint = view.findViewById(R.id.tvSearchHint);
        tvNoResults = view.findViewById(R.id.tvNoResults);

        rvSearchResults.setLayoutManager(new GridLayoutManager(getContext(), 2));
        adapter = new MealAdapter(null, this::onMealClick);
        rvSearchResults.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(SearchViewModel.class);
        viewModel.searchResults.observe(getViewLifecycleOwner(), response -> {
            if (response != null && response.getMeals() != null && !response.getMeals().isEmpty()) {
                adapter.setMeals(response.getMeals());
                rvSearchResults.setVisibility(View.VISIBLE);
                tvNoResults.setVisibility(View.GONE);
                tvSearchHint.setVisibility(View.GONE);
            } else {
                rvSearchResults.setVisibility(View.GONE);
                tvNoResults.setVisibility(View.VISIBLE);
                tvSearchHint.setVisibility(View.GONE);
            }
        });

        EditText etSearch = view.findViewById(R.id.etSearch);
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() == 0) {
                    // Üres mező – mutasd a hint szöveget
                    tvSearchHint.setVisibility(View.VISIBLE);
                    tvNoResults.setVisibility(View.GONE);
                    rvSearchResults.setVisibility(View.GONE);
                } else if (s.length() >= 1) {
                    // 1 betűtől keres
                    tvSearchHint.setVisibility(View.GONE);
                    viewModel.searchMeals(s.toString());
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void onMealClick(Meal meal) {
        Bundle bundle = new Bundle();
        bundle.putString("mealId", meal.getId());
        Navigation.findNavController(requireView())
                .navigate(R.id.action_searchFragment_to_detailFragment, bundle);
    }
}