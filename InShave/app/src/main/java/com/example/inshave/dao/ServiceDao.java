package com.example.inshave.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.inshave.entities.AppService;

import java.util.List;

@Dao
public interface ServiceDao {

    @Insert
    void insertEvent(AppService appService);

    @Update
    void updateEvent(AppService appService);

    @Delete
    void deleteEvent(AppService appService);

    @Query("SELECT * FROM serviceTable")
    //LiveData<List<AppService>> getAllEvent();
   List<AppService> getAllEvent();
    //
    @Query("SELECT * FROM serviceTable WHERE id = :id LIMIT 1")
    AppService getFindEventById(int id);
}

