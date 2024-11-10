package com.example.inshave.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.inshave.entities.Events;

import java.util.List;

@Dao
public interface EventDao {

    @Insert
    void insertEvent(Events events);

    @Update
    void updateEvent(Events events);

    @Delete
    void deleteEvent(Events events);

    @Query("SELECT * FROM eventTable")
    //LiveData<List<Events>> getAllEvent();
   List<Events> getAllEvent();
    //
    @Query("SELECT * FROM eventTable WHERE id LIKE :id LIMIT 1")
    Events getFindEventById(int id);
}

