package com.recipebox.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

@Database(entities = {MealEntity.class, RatingEntity.class}, version = 2)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instance;

    public abstract MealDao mealDao();
    public abstract RatingDao ratingDao();

    static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            database.execSQL(
                    "CREATE TABLE IF NOT EXISTS `ratings` " +
                            "(`mealId` TEXT NOT NULL, `rating` REAL NOT NULL, PRIMARY KEY(`mealId`))"
            );
        }
    };

    public static AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "recipebox_db"
                    )
                    .addMigrations(MIGRATION_1_2)
                    .build();
        }
        return instance;
    }
}