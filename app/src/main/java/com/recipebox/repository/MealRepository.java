package com.recipebox.repository;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.recipebox.database.AppDatabase;
import com.recipebox.database.MealDao;
import com.recipebox.database.MealEntity;
import com.recipebox.network.ApiService;
import com.recipebox.network.CategoryResponse;
import com.recipebox.network.MealResponse;
import com.recipebox.network.RetrofitClient;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MealRepository {

    private final ApiService apiService;
    private final MealDao mealDao;
    private final ExecutorService executor;

    public MealRepository(Context context) {
        apiService = RetrofitClient.getInstance().getApiService();
        mealDao = AppDatabase.getInstance(context).mealDao();
        executor = Executors.newSingleThreadExecutor();
    }

    public MutableLiveData<CategoryResponse> getCategories() {
        MutableLiveData<CategoryResponse> data = new MutableLiveData<>();
        apiService.getCategories().enqueue(new Callback<CategoryResponse>() {
            @Override
            public void onResponse(Call<CategoryResponse> call, Response<CategoryResponse> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                }
            }
            @Override
            public void onFailure(Call<CategoryResponse> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public MutableLiveData<MealResponse> getMealsByCategory(String category) {
        MutableLiveData<MealResponse> data = new MutableLiveData<>();
        apiService.getMealsByCategory(category).enqueue(new Callback<MealResponse>() {
            @Override
            public void onResponse(Call<MealResponse> call, Response<MealResponse> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                }
            }
            @Override
            public void onFailure(Call<MealResponse> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public MutableLiveData<MealResponse> searchMeals(String name) {
        MutableLiveData<MealResponse> data = new MutableLiveData<>();
        apiService.searchMeals(name).enqueue(new Callback<MealResponse>() {
            @Override
            public void onResponse(Call<MealResponse> call, Response<MealResponse> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                }
            }
            @Override
            public void onFailure(Call<MealResponse> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public MutableLiveData<MealResponse> getMealById(String id) {
        MutableLiveData<MealResponse> data = new MutableLiveData<>();
        apiService.getMealById(id).enqueue(new Callback<MealResponse>() {
            @Override
            public void onResponse(Call<MealResponse> call, Response<MealResponse> response) {
                if (response.isSuccessful()) {
                    data.setValue(response.body());
                }
            }
            @Override
            public void onFailure(Call<MealResponse> call, Throwable t) {
                data.setValue(null);
            }
        });
        return data;
    }

    public void insertFavorite(MealEntity meal) {
        executor.execute(() -> mealDao.insert(meal));
    }

    public void deleteFavorite(MealEntity meal) {
        executor.execute(() -> mealDao.delete(meal));
    }

    public LiveData<List<MealEntity>> getAllFavorites() {
        return mealDao.getAllFavorites();
    }

    public MealEntity getFavoriteById(String id) {
        return mealDao.getFavoriteById(id);
    }

    public LiveData<Integer> isFavoriteById(String id) {
        return mealDao.isFavoriteById(id);
    }

    public LiveData<Boolean> isFavorite(String id) {
        MutableLiveData<Boolean> result = new MutableLiveData<>();
        executor.execute(() -> {
            MealEntity meal = mealDao.getFavoriteById(id);
            result.postValue(meal != null);
        });
        return result;
    }
}