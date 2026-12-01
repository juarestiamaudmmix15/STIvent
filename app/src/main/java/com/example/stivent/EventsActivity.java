package com.example.stivent;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import android.content.Intent;

public class EventsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    EventAdapter eventAdapter;
    ArrayList<Event> eventList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_events);

        findViewById(R.id.navEvents).setAlpha(1.0f);
        findViewById(R.id.navHome).setAlpha(0.5f);
        findViewById(R.id.navAbout).setAlpha(0.5f);

        findViewById(R.id.navHome).setOnClickListener(v -> {
            Intent intent = new Intent(EventsActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        findViewById(R.id.navAbout).setOnClickListener(v -> {
            Intent intent = new Intent(EventsActivity.this, AboutActivity.class);
            startActivity(intent);
            finish();
        });

        findViewById(R.id.navEvents).setOnClickListener(v -> {
        });

        recyclerView = findViewById(R.id.recyclerView);

        eventList = new ArrayList<>();
        eventList.add(new Event(
                "STI Intramurals",
                "Sports",
                "December 10, 2026",
                "STI Campus",
                "8:00am - 4:30pm"
        ));

        eventList.add(new Event(
                "IT Week",
                "Academic",
                "December 15, 2026",
                "STI Campus",
                "9:00am - 11:30am"
        ));

        eventList.add(new Event(
                "Christmas Party",
                "Social",
                "December 20, 2026",
                "STI Campus",
                "7:00am - 11:30am"
        ));

        eventList.add(new Event(
                "Junior HighSchool Activity",
                "Social",
                "December 5, 2026",
                "School Auditorium",
                "9:00am - 12:00nn"
        ));

        eventList.add(new Event(
                "STIvent Launch",
                "Social",
                "December 8, 2026",
                "School Gym",
                "8:00am - 12:00nn"
        ));

        eventList.add(new Event(
                "Tagisan ng Talino",
                "Academic",
                "January 14, 2027",
                "School Gymnasium",
                "9:00am - 5:00pm"
        ));

        eventList.add(new Event(
                "Tagisan ng Sining",
                "Academic",
                "January 5&7, 2027",
                "School Gymnasium",
                "8:00am - 5:00pm"
        ));

        eventList.add(new Event(
                "IT Seminar",
                "Academic",
                "December 11, 2026",
                "School Gymnasium",
                "9:00am - 12:00pm"
        ));

        // Set up RecyclerView
        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        // Connect Adapter
        eventAdapter = new EventAdapter(eventList);
        recyclerView.setAdapter(eventAdapter);
    }
}