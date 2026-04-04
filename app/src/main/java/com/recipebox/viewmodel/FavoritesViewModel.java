package com.recipebox.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.recipebox.database.MealEntity;
import com.recipebox.repository.MealRepository;
import java.util.List;

public class FavoritesViewModel extends AndroidViewModel {

    private final MealRepository repository;

    public FavoritesViewModel(Application application) {
        super(application);
        repository = new MealRepository(application);
    }

    public LiveData<List<MealEntity>> getAllFavorites() {
        return repository.getAllFavorites();
    }

    public void deleteFavorite(MealEntity meal) {
        repository.deleteFavorite(meal);
    }
}