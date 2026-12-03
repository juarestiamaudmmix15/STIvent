package com.example.stivent;

import android.os.Bundle;
import android.content.Intent;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class EventDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_details);

        findViewById(R.id.btnBack).setOnClickListener(v -> {
            finish();
        });

        TextView txtName = findViewById(R.id.txtDetailName);
        TextView txtCategory = findViewById(R.id.txtDetailCategory);
        TextView txtDate = findViewById(R.id.txtDetailDate);
        TextView txtTime = findViewById(R.id.txtEventTime);
        TextView txtLocation = findViewById(R.id.txtDetailLocation);
        TextView txtDetails = findViewById(R.id.txtDetailDetails);

        Intent intent = getIntent();

        txtName.setText(getValue(intent, "eventName"));
        txtCategory.setText(getValue(intent, "eventCategory"));
        txtDate.setText(getValue(intent, "eventDate"));
        txtTime.setText(getValue(intent, "eventTime"));
        txtLocation.setText(getValue(intent, "eventLocation"));
        txtDetails.setText(getValue(intent, "eventDetails"));
    }

    private String getValue(Intent intent, String key) {
        String value = intent.getStringExtra(key);

        if (value == null || value.trim().isEmpty()) {
            return "Not specified";
        }

        return value;
    }
}
