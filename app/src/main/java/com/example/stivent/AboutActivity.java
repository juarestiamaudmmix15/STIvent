package com.example.stivent;

import android.os.Bundle;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        findViewById(R.id.navAbout).setAlpha(1.0f);
        findViewById(R.id.navHome).setAlpha(0.5f);
        findViewById(R.id.navEvents).setAlpha(0.5f);

        findViewById(R.id.navHome).setOnClickListener(v -> {
            Intent intent = new Intent(AboutActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        findViewById(R.id.navEvents).setOnClickListener(v -> {
            Intent intent = new Intent(AboutActivity.this, EventsActivity.class);
            startActivity(intent);
            finish();
        });

        findViewById(R.id.navAbout).setOnClickListener(v -> {
        });
    }
}
