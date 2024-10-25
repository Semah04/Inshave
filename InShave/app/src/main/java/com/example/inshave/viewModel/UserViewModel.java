package com.example.inshave.viewModel;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

import com.example.inshave.entities.User;
import com.example.inshave.repository.UserRepository;

public class UserViewModel extends AndroidViewModel {
    private final UserRepository userRepository;
    private final Handler mainHandler; // Declare a Handler

    public UserViewModel(@NonNull Application application) {
        super(application);
        userRepository = new UserRepository(application);
        mainHandler = new Handler(Looper.getMainLooper()); // Initialize the Handler with the main looper
    }

    public void registerUser(User user, UserRegistrationCallback callback) {
        new Thread(() -> {
            User existingUser = userRepository.getUserByEmail(user.getEmail());
            boolean isRegistered = existingUser == null;

            // Post the result to the main thread using the Handler
            mainHandler.post(() -> callback.onUserRegistered(isRegistered));

            if (isRegistered) {
                userRepository.insertUser(user);
            }
        }).start();
    }

    public void loginUser(String email, String password, UserLoginCallback callback) {
        new Thread(() -> {
            User user = userRepository.loginUser(email, password);

            // Post the result to the main thread using the Handler
            mainHandler.post(() -> callback.onLoginResult(user));
        }).start();
    }

    public interface UserRegistrationCallback {
        void onUserRegistered(boolean success);
    }

    public interface UserLoginCallback {
        void onLoginResult(User user);
    }
}
