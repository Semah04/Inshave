package com.example.inshave.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;

import com.example.inshave.R;
import com.example.inshave.databinding.ActivityMainBinding;
import com.example.inshave.fragment.BarberServicesFragment;
import com.example.inshave.fragment.NewsFragment;
import com.example.inshave.fragment.ProfileFragment;
import com.example.inshave.fragment.AboutFragment;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private static final String PREF_FILE = "your_preference_file_name";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Toolbar toolbar = binding.toolbar.appBar;
        setSupportActionBar(toolbar);

        binding.btnNews.setOnClickListener(v -> changeFragment(new NewsFragment(), ""));
        binding.btnfavoris.setOnClickListener(v -> changeFragment(new ProfileFragment(), ""));
        binding.btnEvents.setOnClickListener(v -> changeFragment(new BarberServicesFragment(), ""));

        binding.btnProfile.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, profile.class);
            startActivity(intent);
        });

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
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Logout")
                    .setMessage("Are you sure you want to logout?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        getSharedPreferences(PREF_FILE, MODE_PRIVATE).edit().clear().apply();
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
