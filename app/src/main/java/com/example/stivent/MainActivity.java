package com.example.stivent;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.navHome).setAlpha(1.0f);
        findViewById(R.id.navEvents).setAlpha(0.5f);
        findViewById(R.id.navAbout).setAlpha(0.5f);


        findViewById(R.id.navHome).setOnClickListener(v -> {
        });

        findViewById(R.id.navEvents).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, EventsActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.navAbout).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);
        });

    }
}

