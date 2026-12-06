package com.example.stivent;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnAdminLogin = findViewById(R.id.btnAdminLogin);

        btnAdminLogin.setOnClickListener(v -> {

            Class<?> target = SessionManager.isAdminLoggedIn()
                    ? AdminActivity.class
                    : AdminLoginActivity.class;

            startActivity(new Intent(MainActivity.this, target));
        });

        //Bottom Nav
        BottomNavigationView bottomNav =
                findViewById(R.id.bottom_navigation);

        bottomNav.setSelectedItemId(R.id.nav_home);

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_home) {
                return true;

            } else if (id == R.id.nav_events) {
                startActivity(new Intent(
                        MainActivity.this,
                        EventsActivity.class
                ));
                overridePendingTransition(0, 0);
                return true;

            } else if (id == R.id.nav_about) {
                startActivity(new Intent(
                        MainActivity.this,
                        AboutActivity.class
                ));
                overridePendingTransition(0, 0);
                return true;
            }

            return false;
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (isFinishing() && isTaskRoot()) {
            SessionManager.logoutAdmin();
        }
    }
}
