package com.recipebox.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import java.util.List;

@Dao
public interface MealDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(MealEntity meal);

    @Delete
    void delete(MealEntity meal);

    @Query("SELECT * FROM favorites")
    LiveData<List<MealEntity>> getAllFavorites();

    @Query("SELECT COUNT(*) FROM favorites WHERE id = :id")
    LiveData<Integer> isFavoriteById(String id);

    @Query("SELECT * FROM favorites WHERE id = :id")
    MealEntity getFavoriteById(String id);
}