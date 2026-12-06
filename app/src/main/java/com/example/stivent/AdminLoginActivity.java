
package com.example.stivent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AdminLoginActivity extends AppCompatActivity {

    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "stivent123";

    EditText editUsername, editPassword;
    Button btnLogin, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login);

        editUsername = findViewById(R.id.editUsername);
        editPassword = findViewById(R.id.editPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnBack = findViewById(R.id.btnBack);

        btnLogin.setOnClickListener(v -> loginAdmin());

        btnBack.setOnClickListener(v -> finish());
    }

    private void loginAdmin() {

        String username = editUsername.getText().toString().trim();
        String password = editPassword.getText().toString();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this,
                    "Please enter your username and password.",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (username.equals(ADMIN_USERNAME)
                && password.equals(ADMIN_PASSWORD)) {

            SessionManager.loginAdmin();

            Toast.makeText(this,
                    "Login successful!",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(
                    AdminLoginActivity.this,
                    AdminActivity.class
            );

            startActivity(intent);
            finish();

        } else {
            Toast.makeText(this,
                    "Incorrect username or password.",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
