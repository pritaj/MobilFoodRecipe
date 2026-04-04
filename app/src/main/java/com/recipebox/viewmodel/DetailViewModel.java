package com.recipebox.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.recipebox.database.MealEntity;
import com.recipebox.network.MealResponse;
import com.recipebox.repository.MealRepository;
import java.util.List;

public class DetailViewModel extends AndroidViewModel {

    private final MealRepository repository;
    public MutableLiveData<MealResponse> mealDetail = new MutableLiveData<>();

    public DetailViewModel(Application application) {
        super(application);
        repository = new MealRepository(application);
    }

    public LiveData<Integer> isFavorite(String id) {
        return repository.isFavoriteById(id);
    }

    public void getMealById(String id) {
        repository.getMealById(id).observeForever(response -> {
            mealDetail.setValue(response);
        });
    }

    public void insertFavorite(MealEntity meal) {
        repository.insertFavorite(meal);
    }

    public void deleteFavorite(MealEntity meal) {
        repository.deleteFavorite(meal);
    }

    public LiveData<List<MealEntity>> getAllFavorites() {
        return repository.getAllFavorites();
    }
}