package com.example.stivent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AdminActivity extends AppCompatActivity {

    private RecyclerView recyclerAdminEvents;
    private Button btnAddEvent;
    private DatabaseHelper databaseHelper;
    private AdminEventAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        recyclerAdminEvents = findViewById(R.id.recyclerAdminEvents);
        btnAddEvent = findViewById(R.id.btnAddEvent);

        databaseHelper = new DatabaseHelper(this);

        recyclerAdminEvents.setLayoutManager(
                new LinearLayoutManager(this)
        );

        btnAddEvent.setOnClickListener(v -> {
            Intent intent = new Intent(
                    AdminActivity.this,
                    AddEditEventActivity.class
            );
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadEvents();
    }

    private void loadEvents() {
        ArrayList<Event> events = databaseHelper.getAllEvents();

        adapter = new AdminEventAdapter(
                events,
                new AdminEventAdapter.OnEventActionListener() {

                    @Override
                    public void onEdit(Event event) {
                        editEvent(event);
                    }

                    @Override
                    public void onDelete(Event event) {
                        deleteEvent(event);
                    }
                }
        );

        recyclerAdminEvents.setAdapter(adapter);
    }

    private void editEvent(Event event) {
        Intent intent = new Intent(
                AdminActivity.this,
                AddEditEventActivity.class
        );

        intent.putExtra("eventId", event.getEventId());
        startActivity(intent);
    }

    private void deleteEvent(Event event) {
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Delete Event")
                .setMessage(
                        "Are you sure you want to delete "
                                + event.getEventName() + "?"
                )
                .setPositiveButton("Delete", (dialog, which) -> {
                    boolean deleted = databaseHelper.deleteEvent(
                            event.getEventId()
                    );

                    if (deleted) {
                        Toast.makeText(
                                this,
                                "Event deleted successfully.",
                                Toast.LENGTH_SHORT
                        ).show();

                        loadEvents();
                    } else {
                        Toast.makeText(
                                this,
                                "Unable to delete event.",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
