package com.example.inshave.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.inshave.dao.UserDao;
import com.example.inshave.database.DBUser;
import com.example.inshave.entities.User;


public class UserRepository {
    private final UserDao userDao;

    public UserRepository(Application application) {
        DBUser db = DBUser.getDatabase(application);  // This needs Application context
        userDao = db.userDao();
    }
    public String getUserFullName(int userId) {
        User user = userDao.getUserById(userId);  // Returns User object
        return user != null ? user.getFirstName() + " " + user.getLastName() : "";
    }


    public void insertUser(User user) {
        new Thread(() -> userDao.insert(user)).start();
    }

    public User getUserByEmail(String email) {
        return userDao.checkUserExistence(email);
    }

    public User loginUser(String email, String password) {
        return userDao.login(email, password);
    }

    public LiveData<User> getUserById(int id) {
        return userDao.findUserById(id);
    }

    public void updateUser(User user) {
        new Thread(() -> userDao.updateUser(user)).start();
    }

}
