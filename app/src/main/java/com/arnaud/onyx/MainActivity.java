package com.arnaud.onyx;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity {

    EditText emailBox, passwordBox;
    Button btnEnter;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mAuth = FirebaseAuth.getInstance();

        emailBox = findViewById(R.id.emailBox);
        passwordBox = findViewById(R.id.passwordBox);
        btnEnter = findViewById(R.id.btnEnter);

        btnEnter.setOnClickListener(v -> {
            String email = emailBox.getText().toString();
            String pass = passwordBox.getText().toString();

            if(email.isEmpty() || pass.isEmpty()){
                Toast.makeText(MainActivity.this, "Remplissez tout.", Toast.LENGTH_SHORT).show();
                return;
            }
            login(email, pass);
        });
    }

    // C'est ici que la magie opère : Au démarrage de l'appli
    @Override
    public void onStart() {
        super.onStart();
        // On vérifie si un utilisateur est déjà connecté
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if(currentUser != null){
            // Si oui, on l'envoie direct vers son écran sans passer par la case départ
            updateUI(currentUser);
        }
    }

    void login(String email, String pass) {
        mAuth.signInWithEmailAndPassword(email, pass)
                .addOnCompleteListener(task -> {
                    if(task.isSuccessful()){
                        updateUI(mAuth.getCurrentUser());
                    } else {
                        Toast.makeText(MainActivity.this, "Erreur : " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }

    // La fonction d'aiguillage centralisée
    void updateUI(FirebaseUser user) {
        if (user != null) {
            if (user.getEmail().equals("admin@onyx.com")) {
                startActivity(new Intent(MainActivity.this, AdminActivity.class));
            } else {
                startActivity(new Intent(MainActivity.this, SlaveActivity.class));
            }
            finish(); // On ferme l'écran de connexion pour qu'on ne puisse pas revenir en arrière
        }
    }
}