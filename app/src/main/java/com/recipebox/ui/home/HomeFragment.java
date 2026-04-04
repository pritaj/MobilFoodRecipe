package com.recipebox.ui.home;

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
import com.recipebox.adapter.CategoryAdapter;
import com.recipebox.network.Category;
import com.recipebox.viewmodel.HomeViewModel;

public class HomeFragment extends Fragment {

    private HomeViewModel viewModel;
    private CategoryAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView rvCategories = view.findViewById(R.id.rvCategories);
        rvCategories.setLayoutManager(new GridLayoutManager(getContext(), 2));

        adapter = new CategoryAdapter(null, this::onCategoryClick);
        rvCategories.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(HomeViewModel.class);
        viewModel.getCategories().observe(getViewLifecycleOwner(), response -> {
            if (response != null && response.getCategories() != null) {
                adapter.setCategories(response.getCategories());
            }
        });
    }

    private void onCategoryClick(Category category) {
        Bundle bundle = new Bundle();
        bundle.putString("categoryName", category.getName());
        Navigation.findNavController(requireView())
                .navigate(R.id.action_homeFragment_to_detailFragment, bundle);
    }
}