package com.example.inshave.ui;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;



import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;


import com.example.inshave.R;
import com.example.inshave.entities.User;
import com.example.inshave.viewModel.UserViewModel;

public class ChangeUserInfo extends AppCompatActivity {
    private EditText firstNameEditText, lastNameEditText, phoneEditText;
    private UserViewModel userViewModel;
    private int userId; // Pour stocker l'ID de l'utilisateur connecté
    private String userEmail; // Variable pour stocker l'email de l'utilisateur
    private String userPassword; // Variable pour stocker le mot de passe de l'utilisateur

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_user_info);

        // Récupérer les références aux EditTexts et au bouton
        firstNameEditText = findViewById(R.id.firstNameEditText);
        lastNameEditText = findViewById(R.id.lastNameEditText);
        phoneEditText = findViewById(R.id.phoneEditText);
        Button saveButton = findViewById(R.id.saveButton);

        // Initialiser le ViewModel
        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);

        // Récupérer l'ID de l'utilisateur connecté depuis SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        userId = sharedPreferences.getInt("userId", -1);

        // Charger les informations actuelles de l'utilisateur
        if (userId != -1) {
            userViewModel.getUserById(userId).observe(this, user -> {
                if (user != null) {
                    // Charger les informations actuelles de l'utilisateur dans les champs
                    firstNameEditText.setText(user.getFirstName());
                    lastNameEditText.setText(user.getLastName());
                    phoneEditText.setText(user.getPhone());

                    // Stocker l'email et le mot de passe actuels pour les utiliser lors de la mise à jour
                    userEmail = user.getEmail();
                    userPassword = user.getPassword();
                }
            });
        }

        // Sauvegarder les modifications
        saveButton.setOnClickListener(v -> {
            String newFirstName = firstNameEditText.getText().toString();
            String newLastName = lastNameEditText.getText().toString();
            String newPhone = phoneEditText.getText().toString();

            if (!newFirstName.isEmpty() && !newLastName.isEmpty() && !newPhone.isEmpty()) {
                // Créer un nouvel objet User avec les nouvelles informations
                // Utiliser l'email et le mot de passe existants pour éviter qu'ils ne soient nuls
                User updatedUser = new User(userId, newFirstName, newLastName,newPhone , userEmail, userPassword);

                // Mettre à jour l'utilisateur dans la base de données
                userViewModel.updateUser(updatedUser);

                Toast.makeText(ChangeUserInfo.this, "Informations mises à jour avec succès", Toast.LENGTH_SHORT).show();
                finish(); // Fermer l'activité une fois les modifications sauvegardées
            } else {
                Toast.makeText(ChangeUserInfo.this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            }
        });
    }
}