package com.example.inshave.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;

import com.example.inshave.R;
import com.example.inshave.databinding.ActivityMainBinding;
import com.example.inshave.fragment.BarberServicesFragment;
import com.example.inshave.fragment.NewsFragment;
import com.example.inshave.fragment.Favorites;
import com.example.inshave.fragment.AboutFragment;
import com.example.inshave.fragment.ShopFragment;
import com.example.inshave.repository.UserRepository;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private static final String PREF_FILE = "your_preference_file_name";
    private UserRepository userRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Initialize the UserRepository with getApplication() to get Application context
        userRepository = new UserRepository(getApplication());  // Fix here

        Toolbar toolbar = binding.toolbar.appBar;
        setSupportActionBar(toolbar);

        // Set up button click listeners
        binding.btnNews.setOnClickListener(v -> changeFragment(new NewsFragment(), ""));
        binding.btnfavoris.setOnClickListener(v -> changeFragment(new Favorites(), ""));
        binding.btnEvents.setOnClickListener(v -> changeFragment(new BarberServicesFragment(), ""));
        binding.shop.setOnClickListener(v -> changeFragment(new ShopFragment(), ""));


        binding.btnProfile.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, profile.class);
            startActivity(intent);
        });

        // Get user ID from SharedPreferences (assuming it's saved when the user logs in)
        SharedPreferences sharedPreferences = getSharedPreferences(PREF_FILE, MODE_PRIVATE);
        int userId = sharedPreferences.getInt("userId", -1);

        if (userId != -1) {
            // Fetch user details from the repository
            userRepository.getUserById(userId).observe(this, user -> {
                if (user != null) {
                    // Log the fetched user data
                    Log.d("MainActivity", "User data fetched: " + user.getFirstName() + " " + user.getLastName());

                    // Set the user's full name (or email, or any other info) in the TextView
                    TextView txtEmail = findViewById(R.id.txtEmail);
                    String userName = user.getFirstName() + " " + user.getLastName();
                    txtEmail.setText(userName); // Update TextView with user's name

                    // Optionally, show a toast for debugging
                    Toast.makeText(MainActivity.this, "User: " + userName, Toast.LENGTH_SHORT).show();
                } else {
                    // Log and Toast when the user is not found
                    Log.d("MainActivity", "User not found.");
                    Toast.makeText(MainActivity.this, "User not found", Toast.LENGTH_SHORT).show();
                }
            });
        } else {
            Log.d("MainActivity", "User ID is not available.");
            Toast.makeText(MainActivity.this, "User ID is not available", Toast.LENGTH_SHORT).show();
        }

        // Set initial fragment
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, new NewsFragment())
                .commit();
    }

    private void changeFragment(Fragment fragment, String name) {
        if (name.isEmpty()) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .commit();
        } else {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(name)
                    .commit();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_toolbar, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.infoMenu) {
            changeFragment(new AboutFragment(), "AboutMe");
            return true;
        } else if (item.getItemId() == R.id.logoutMenu) {
            // Show confirmation dialog for logout
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Logout")
                    .setMessage("Are you sure you want to logout?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        // Clear SharedPreferences (logout)
                        getSharedPreferences(PREF_FILE, MODE_PRIVATE).edit().clear().apply();

                        // Show a toast confirming logout
                        Toast.makeText(MainActivity.this, "Logged out successfully", Toast.LENGTH_SHORT).show();

                        // Redirect to Login Activity
                        Intent intent = new Intent(MainActivity.this, Login.class);
                        startActivity(intent);

                        // Close the MainActivity
                        finish();
                    })
                    .setNegativeButton("No", (dialog, which) -> dialog.dismiss())
                    .create()
                    .show();
            return true;
        } else {
            return super.onOptionsItemSelected(item);
        }
    }
}
