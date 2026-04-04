package com.recipebox.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.recipebox.network.CategoryResponse;
import com.recipebox.repository.MealRepository;

public class HomeViewModel extends AndroidViewModel {

    private final MealRepository repository;
    private MutableLiveData<CategoryResponse> categories;

    public HomeViewModel(Application application) {
        super(application);
        repository = new MealRepository(application);
    }

    public MutableLiveData<CategoryResponse> getCategories() {
        if (categories == null) {
            categories = repository.getCategories();
        }
        return categories;
    }
}