package com.recipebox.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.recipebox.network.MealResponse;
import com.recipebox.repository.MealRepository;

public class MealsViewModel extends AndroidViewModel {

    private final MealRepository repository;

    public MealsViewModel(Application application) {
        super(application);
        repository = new MealRepository(application);
    }

    public MutableLiveData<MealResponse> getMealsByCategory(String category) {
        return repository.getMealsByCategory(category);
    }
}