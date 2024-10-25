package com.example.inshave.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.inshave.R;
import com.example.inshave.entities.User;
import com.example.inshave.viewModel.UserViewModel;

public class Register extends AppCompatActivity {

    private UserViewModel userViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        // Initialisation du ViewModel
        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.register), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // navigate to login
        TextView loginTxt = findViewById(R.id.loginLink);
        loginTxt.setOnClickListener(view -> {
            Intent intent = new Intent(Register.this, Login.class);
            startActivity(intent);
        });

        // Ajoute un nouvel utilisateur lors du clic sur le bouton d'inscription
        findViewById(R.id.signupButton).setOnClickListener(v -> {
            String firstName = ((EditText) findViewById(R.id.firstNameField)).getText().toString();
            String lastName = ((EditText) findViewById(R.id.lastNameField)).getText().toString();
            String email = ((EditText) findViewById(R.id.emailField)).getText().toString();
            String phone = ((EditText) findViewById(R.id.phoneField)).getText().toString();
            String password = ((EditText) findViewById(R.id.passwordField)).getText().toString();

            if (!firstName.isEmpty() && !lastName.isEmpty() && !email.isEmpty() && !phone.isEmpty() && !password.isEmpty()) {
                User user = new User(firstName, lastName, email, phone, password);

                // Enregistrement de l'utilisateur
                userViewModel.registerUser(user, success -> {
                    if (success) {
                        Toast.makeText(this, "Utilisateur enregistré avec succès", Toast.LENGTH_SHORT).show();
                        // Redirection vers la page de login après enregistrement réussi
                        Intent intent = new Intent(Register.this, Login.class);
                        startActivity(intent);
                    } else {
                        Toast.makeText(this, "L'utilisateur existe déjà", Toast.LENGTH_SHORT).show();
                    }
                });
            } else {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
