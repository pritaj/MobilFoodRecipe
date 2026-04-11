package com.recipebox.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity(tableName = "ratings")
public class RatingEntity {

    @PrimaryKey
    @NonNull
    private String mealId;

    private float rating;

    public RatingEntity(@NonNull String mealId, float rating) {
        this.mealId = mealId;
        this.rating = rating;
    }

    @NonNull
    public String getMealId() { return mealId; }
    public float getRating() { return rating; }
}