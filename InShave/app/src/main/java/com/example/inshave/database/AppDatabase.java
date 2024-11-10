package com.example.inshave.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.inshave.dao.UserDao;
import com.example.inshave.entities.Events;
import com.example.inshave.entities.User;

@Database(entities = {User.class}, version = 1)
public  abstract class AppDatabase extends RoomDatabase {
    // Ajouter les DAOs correspondants
    public abstract UserDao userDao();


    private static volatile AppDatabase INSTANCE;

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "app_database")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}