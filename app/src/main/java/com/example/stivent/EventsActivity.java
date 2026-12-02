package com.example.stivent;

import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import android.content.Intent;
import android.widget.LinearLayout;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class EventsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    EventAdapter eventAdapter;
    ArrayList<Event> eventList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_events);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setSelectedItemId(R.id.nav_events);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            //home
            if (id == R.id.nav_events) {
                return true;
            } else if (id == R.id.nav_home) {
                startActivity(new Intent(this, MainActivity.class));
                overridePendingTransition(0, 0);
                return true;
            } else if (id == R.id.nav_events) {
                startActivity(new Intent(this, EventsActivity.class));
                overridePendingTransition(0, 0);
                return true;
            } else if (id == R.id.nav_about) {
                startActivity(new Intent(this, AboutActivity.class));
                overridePendingTransition(0, 0);
                return true;
            }
            return false;
        });

        recyclerView = findViewById(R.id.recyclerView);

        eventList = new ArrayList<>();
        eventList.add(new Event(
                "STI Intramurals",
                "Sports",
                "December 10, 2026",
                "STI Campus",
                "8:00am - 4:30pm",
                "The STI Intramurals is a sports event that allows students to showcase their athletic abilities, teamwork, and sportsmanship through various competitions. It promotes physical fitness, camaraderie, and school spirit among students."

        ));

        eventList.add(new Event(
                "IT Week",
                "Academic",
                "December 15, 2026",
                "STI Campus",
                "9:00am - 11:30am",
                "The BSHM Seminar provides Hospitality Management students with valuable knowledge and insights about the hospitality and tourism industry. It aims to enhance their professional skills and prepare them for future career opportunities."
        ));

        eventList.add(new Event(
                "Christmas Party",
                "Social",
                "December 20, 2026",
                "STI Campus",
                "7:00am - 11:30am",
                "The Teacher's Party is a special celebration organized to recognize and appreciate the dedication and hard work of teachers. It promotes friendship, unity, and stronger relationships among faculty members and staff."
        ));

        eventList.add(new Event(
                "Junior HighSchool Activity",
                "Social",
                "December 5, 2026",
                "School Auditorium",
                "9:00am - 12:00nn",
                "The Junior High School Activity Program provides students with opportunities to participate in educational, recreational, and interactive activities. It encourages creativity, confidence, teamwork, and active student participation."
        ));

        eventList.add(new Event(
                "STIvent Launch",
                "Social",
                "December 1, 2026",
                "School Gym",
                "8:00am - 12:00nn",
                "The STIvent Mock-up Application Launch introduces a proposed digital application designed to make school event information more accessible and organized. It showcases the application's features and demonstrates how technology can improve event management and communication within the STI community."
        ));

        eventList.add(new Event(
                "Tagisan ng Talino",
                "Academic",
                "December 12, 2026",
                "School Gymnasium",
                "8:00am - 5:00pm",
                "Tagisan ng Talino is an academic competition that challenges students to demonstrate their knowledge, intelligence, and critical-thinking skills. It promotes academic excellence, confidence, and healthy competition among participants."
        ));

        eventList.add(new Event(
                "IT Seminar",
                "Academic",
                "December 15, 2026",
                "School Gymnasium",
                "1:00pm - 3:30pm",
                "The IT Seminar provides Information Technology students with additional knowledge about technological advancements, innovations, and industry trends. It aims to enhance their technical skills and prepare them for future opportunities in the IT industry."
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