package com.example.inshave.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.inshave.dao.UserDao;
import com.example.inshave.entities.User;

@Database(entities = {User.class}, version = 1)
public  abstract class DBUser extends RoomDatabase {
    // Ajouter les DAOs correspondants
    public abstract UserDao userDao();


    private static volatile DBUser INSTANCE;

    public static DBUser getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (DBUser.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    DBUser.class, "users_db")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}