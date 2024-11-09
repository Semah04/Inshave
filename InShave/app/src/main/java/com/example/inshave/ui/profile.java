package com.example.inshave.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.example.inshave.R;
import com.example.inshave.entities.User;
import com.example.inshave.viewModel.UserViewModel;

public class profile extends AppCompatActivity {

    private TextView firstNameTextView;
    private TextView lastNameTextView;
    private TextView emailTextView;
    private TextView phoneTextView;
    private UserViewModel userViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Initialiser les TextViews
        firstNameTextView = findViewById(R.id.firstName);
        lastNameTextView = findViewById(R.id.lastName);
        emailTextView = findViewById(R.id.email);
        phoneTextView = findViewById(R.id.phone);

        // Initialiser le ViewModel pour récupérer l'utilisateur
        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);

        // Récupérer l'ID de l'utilisateur connecté depuis SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        int userId = sharedPreferences.getInt("userId", -1);  // Récupérer l'ID, défaut à -1 si non trouvé

        if (userId != -1) {
            // Observer pour récupérer les informations de l'utilisateur
            userViewModel.getUserById(userId).observe(this, new Observer<User>() {
                @Override
                public void onChanged(User user) {
                    if (user != null) {
                        // Afficher les informations de l'utilisateur dans les TextViews
                        firstNameTextView.setText(user.getFirstName());
                        lastNameTextView.setText(user.getLastName());
                        emailTextView.setText(user.getEmail());
                        phoneTextView.setText(user.getPhone());// Ajoutez cela si vous avez un champ de naissance
                    } else {
                        // Si l'utilisateur n'est pas trouvé, vous pouvez afficher un message d'erreur ou autre
                        firstNameTextView.setText("Utilisateur non trouvé");
                    }
                }
            });
        } else {
            // Si l'ID de l'utilisateur est -1 (non trouvé), afficher un message d'erreur ou rediriger vers la page de connexion
            firstNameTextView.setText("Utilisateur non connecté");
        }

        Button editInfosButton = findViewById(R.id.editinfos);
        editInfosButton.setOnClickListener(v -> {
            Intent intent = new Intent(profile.this, ChangeUserInfo.class);
            startActivity(intent);
        });

    }
}