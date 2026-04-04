package com.recipebox.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.recipebox.network.MealResponse;
import com.recipebox.repository.MealRepository;

public class SearchViewModel extends AndroidViewModel {

    private final MealRepository repository;
    public MutableLiveData<MealResponse> searchResults = new MutableLiveData<>();

    public SearchViewModel(Application application) {
        super(application);
        repository = new MealRepository(application);
    }

    public void searchMeals(String name) {
        repository.searchMeals(name).observeForever(response -> {
            searchResults.setValue(response);
        });
    }
}