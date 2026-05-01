package com.recipebox.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

@Dao
public interface RatingDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertOrUpdate(RatingEntity rating);

    @Query("SELECT * FROM ratings WHERE mealId = :mealId")
    LiveData<RatingEntity> getRatingByMealId(String mealId);

    @Query("SELECT * FROM ratings WHERE mealId = :mealId")
    RatingEntity getRatingByMealIdSync(String mealId);
}