package com.recipebox.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.recipebox.network.CategoryResponse;
import com.recipebox.repository.MealRepository;

public class HomeViewModel extends ViewModel {

    private final MealRepository repository;
    private MutableLiveData<CategoryResponse> categories;

    public HomeViewModel() {
        repository = new MealRepository();
    }

    public MutableLiveData<CategoryResponse> getCategories() {
        if (categories == null) {
            categories = repository.getCategories();
        }
        return categories;
    }
}