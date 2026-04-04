package com.recipebox.repository;

import androidx.lifecycle.MutableLiveData;
import com.recipebox.network.ApiService;
import com.recipebox.network.CategoryResponse;
import com.recipebox.network.MealResponse;
import com.recipebox.network.RetrofitClient;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MealRepository {

    private final ApiService apiService;

    public MealRepository() {
        apiService = RetrofitClient.getInstance().getApiService();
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
}