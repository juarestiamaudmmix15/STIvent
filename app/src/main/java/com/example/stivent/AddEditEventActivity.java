package com.example.stivent;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class AddEditEventActivity extends AppCompatActivity {

    private TextView txtFormTitle;

    private EditText editEventName;
    private EditText editEventCategory;
    private EditText editEventDate;
    private EditText editEventLocation;
    private EditText editEventTime;
    private EditText editEventDetails;
    private EditText editTargetLevels;
    private EditText editTargetPrograms;

    private Button btnSaveEvent;
    private Button btnCancelEvent;

    private DatabaseHelper databaseHelper;

    private int eventId = -1;

    private final ArrayList<String> validLevels = new ArrayList<>(
            Arrays.asList(
                    "Junior High School",
                    "Senior High School",
                    "College"
            )
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_event);

        txtFormTitle = findViewById(R.id.txtFormTitle);

        editEventName = findViewById(R.id.editEventName);
        editEventCategory = findViewById(R.id.editEventCategory);
        editEventDate = findViewById(R.id.editEventDate);
        editEventLocation = findViewById(R.id.editEventLocation);
        editEventTime = findViewById(R.id.editEventTime);
        editEventDetails = findViewById(R.id.editEventDetails);
        editTargetLevels = findViewById(R.id.editTargetLevels);
        editTargetPrograms = findViewById(R.id.editTargetPrograms);

        btnSaveEvent = findViewById(R.id.btnSaveEvent);
        btnCancelEvent = findViewById(R.id.btnCancelEvent);

        databaseHelper = new DatabaseHelper(this);

        eventId = getIntent().getIntExtra("eventId", -1);

        if (eventId != -1) {
            txtFormTitle.setText("Edit Event");
            loadEventDetails();
        } else {
            txtFormTitle.setText("Add New Event");
        }

        btnSaveEvent.setOnClickListener(v -> saveEvent());

        btnCancelEvent.setOnClickListener(v -> finish());
    }

    private void loadEventDetails() {
        ArrayList<Event> events = databaseHelper.getAllEvents();

        for (Event event : events) {
            if (event.getEventId() == eventId) {

                editEventName.setText(event.getEventName());
                editEventCategory.setText(event.getEventCategory());
                editEventDate.setText(event.getEventDate());
                editEventLocation.setText(event.getEventLocation());
                editEventTime.setText(event.getEventTime());
                editEventDetails.setText(event.getEventDetails());

                editTargetLevels.setText(
                        joinList(event.getTargetLevels())
                );

                editTargetPrograms.setText(
                        joinList(event.getTargetPrograms())
                );

                return;
            }
        }

        Toast.makeText(
                this,
                "Event not found.",
                Toast.LENGTH_SHORT
        ).show();

        finish();
    }

    private void saveEvent() {

        String name = editEventName.getText().toString().trim();
        String category = editEventCategory.getText().toString().trim();
        String date = editEventDate.getText().toString().trim();
        String location = editEventLocation.getText().toString().trim();
        String time = editEventTime.getText().toString().trim();
        String details = editEventDetails.getText().toString().trim();

        String levelsText = editTargetLevels.getText().toString().trim();
        String programsText = editTargetPrograms.getText().toString().trim();

        if (name.isEmpty() || category.isEmpty()
                || date.isEmpty() || location.isEmpty()
                || time.isEmpty() || details.isEmpty()
                || levelsText.isEmpty()) {

            Toast.makeText(
                    this,
                    "Please complete all required fields.",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        ArrayList<String> targetLevels = splitList(levelsText);
        ArrayList<String> targetPrograms = splitList(programsText);

        if (targetLevels.isEmpty()) {
            Toast.makeText(
                    this,
                    "Please enter at least one valid school level.",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        for (String level : targetLevels) {
            if (!validLevels.contains(level)) {
                Toast.makeText(
                        this,
                        "Invalid school level: " + level,
                        Toast.LENGTH_LONG
                ).show();

                return;
            }
        }

        Event event = new Event(
                eventId,
                name,
                category,
                date,
                location,
                time,
                details,
                targetLevels,
                targetPrograms
        );

        boolean success;

        if (eventId == -1) {
            success = databaseHelper.addEvent(event) != -1;
        } else {
            success = databaseHelper.updateEvent(event);
        }

        if (success) {
            Toast.makeText(
                    this,
                    eventId == -1
                            ? "Event added successfully."
                            : "Event updated successfully.",
                    Toast.LENGTH_SHORT
            ).show();

            finish();

        } else {
            Toast.makeText(
                    this,
                    "Unable to save event.",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    private ArrayList<String> splitList(String text) {
        ArrayList<String> list = new ArrayList<>();

        if (text.isEmpty()) {
            return list;
        }

        String[] values = text.split(",");

        for (String value : values) {
            String item = value.trim();

            if (!item.isEmpty() && !list.contains(item)) {
                list.add(item);
            }
        }

        return list;
    }

    private String joinList(ArrayList<String> list) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < list.size(); i++) {
            result.append(list.get(i));

            if (i < list.size() - 1) {
                result.append(", ");
            }
        }

        return result.toString();
    }
}
