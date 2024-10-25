package com.example.inshave.repository;

import android.app.Application;

import com.example.inshave.dao.UserDao;
import com.example.inshave.database.AppDatabase;
import com.example.inshave.entities.User;


public class UserRepository {
    private final UserDao userDao;

    public UserRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        userDao = db.userDao();
    }

    public void insertUser(User user) {
        userDao.insert(user); // Assure-toi que cette méthode est bien définie
    }

    public User getUserByEmail(String email) {
        return userDao.checkUserExistence(email); // Assure-toi que cette méthode est bien définie
    }

    public User loginUser(String email, String password) {
        return userDao.login(email, password); // Assure-toi que cette méthode est bien définie
    }
}
