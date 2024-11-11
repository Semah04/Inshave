package com.example.inshave.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.inshave.entities.User;
@Dao
public interface UserDao {
    @Insert
    void insert(User user);
    @Update
    void updateUser(User user);
    @Query("SELECT * FROM users WHERE email = :email AND password = :password")
    User login(String email, String password);

    @Query("SELECT * FROM users WHERE email = :email")
    User checkUserExistence(String email);

    @Query("SELECT * FROM users WHERE id = :userId LIMIT 1")
    User getUserById(int userId);
    @Query("SELECT * FROM users WHERE id = :userId LIMIT 1")
    LiveData<User> findUserById(int userId);
    
}
