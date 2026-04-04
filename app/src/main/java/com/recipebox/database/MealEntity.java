package com.recipebox.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity(tableName = "favorites")
public class MealEntity {

    @PrimaryKey
    @NonNull
    private String id;
    private String name;
    private String thumbnail;

    public MealEntity(@NonNull String id, String name, String thumbnail) {
        this.id = id;
        this.name = name;
        this.thumbnail = thumbnail;
    }

    @NonNull
    public String getId() { return id; }
    public String getName() { return name; }
    public String getThumbnail() { return thumbnail; }
}