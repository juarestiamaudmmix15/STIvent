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

        // Connect XML TextViews
        TextView txtName = findViewById(R.id.txtDetailName);
        TextView txtCategory = findViewById(R.id.txtDetailCategory);
        TextView txtDate = findViewById(R.id.txtDetailDate);
        TextView txtTime = findViewById(R.id.txtEventTime);
        TextView txtLocation = findViewById(R.id.txtDetailLocation);
        TextView txtTime = findViewById(R.id.txtDetailTime);
        TextView txtDetails = findViewById(R.id.txtDetailDetails);


        // Receive event information
        Intent intent = getIntent();

        txtName.setText(intent.getStringExtra("eventName"));
        txtCategory.setText(intent.getStringExtra("eventCategory"));
        txtDate.setText(intent.getStringExtra("eventDate"));
        txtLocation.setText(intent.getStringExtra("eventLocation"));
        txtTime.setText(intent.getStringExtra("eventTime"));
        txtDetails.setText(intent.getStringExtra("eventDetails"));
    }
}
