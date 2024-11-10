package com.example.inshave.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.example.inshave.dao.EventDao;
import com.example.inshave.entities.Events;

@Database(entities = {Events.class}, version = 1, exportSchema = false)
public abstract class AppDatabase1 extends RoomDatabase {

    private static volatile AppDatabase1 instance;

    public abstract EventDao eventDao();

    public static synchronized AppDatabase1 getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase1.class, "wass")
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}
