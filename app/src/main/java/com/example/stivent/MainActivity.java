package com.example.stivent;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private DatabaseHelper databaseHelper;

    // Total events
    private TextView txtTotalEvents;

    // Featured event
    private TextView txtFeaturedName;
    private TextView txtFeaturedCategory;
    private TextView txtFeaturedDate;
    private TextView txtFeaturedLocation;
    private TextView txtFeaturedTime;
    private TextView btnFeaturedDetails;

    // Upcoming activity 1
    private TextView txtUpcomingName1;
    private TextView txtUpcomingDate1;
    private LinearLayout cardUpcoming1;

    // Upcoming activity 2
    private TextView txtUpcomingName2;
    private TextView txtUpcomingDate2;
    private LinearLayout cardUpcoming2;

    private Event featuredEvent;

    private final SimpleDateFormat dateFormat =
            new SimpleDateFormat("MMMM d, yyyy", Locale.ENGLISH);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        databaseHelper = new DatabaseHelper(this);

        // Connect total event count
        txtTotalEvents = findViewById(R.id.txtTotalEvents);

        // Connect featured event views
        txtFeaturedName = findViewById(R.id.txtFeaturedName);
        txtFeaturedCategory = findViewById(R.id.txtFeaturedCategory);
        txtFeaturedDate = findViewById(R.id.txtFeaturedDate);
        txtFeaturedLocation = findViewById(R.id.txtFeaturedLocation);
        txtFeaturedTime = findViewById(R.id.txtFeaturedTime);
        btnFeaturedDetails = findViewById(R.id.btnFeaturedDetails);

        // Connect first upcoming activity
        cardUpcoming1 = findViewById(R.id.cardUpcoming1);
        txtUpcomingName1 = findViewById(R.id.txtUpcomingName1);
        txtUpcomingDate1 = findViewById(R.id.txtUpcomingDate1);

        // Connect second upcoming activity
        cardUpcoming2 = findViewById(R.id.cardUpcoming2);
        txtUpcomingName2 = findViewById(R.id.txtUpcomingName2);
        txtUpcomingDate2 = findViewById(R.id.txtUpcomingDate2);

        // Admin button
        Button btnAdminLogin = findViewById(R.id.btnAdminLogin);

        btnAdminLogin.setOnClickListener(v -> {

            Class<?> target = SessionManager.isAdminLoggedIn()
                    ? AdminActivity.class
                    : AdminLoginActivity.class;

            startActivity(new Intent(MainActivity.this, target));
        });

        // Featured event details button
        btnFeaturedDetails.setOnClickListener(v -> {

            if (featuredEvent != null) {

                Intent intent = new Intent(
                        MainActivity.this,
                        EventDetailsActivity.class
                );

                intent.putExtra("eventName",
                        featuredEvent.getEventName());

                intent.putExtra("eventCategory",
                        featuredEvent.getEventCategory());

                intent.putExtra("eventDate",
                        featuredEvent.getEventDate());

                intent.putExtra("eventTime",
                        featuredEvent.getEventTime());

                intent.putExtra("eventLocation",
                        featuredEvent.getEventLocation());

                intent.putExtra("eventDetails",
                        featuredEvent.getEventDetails());

                intent.putStringArrayListExtra(
                        "targetLevels",
                        featuredEvent.getTargetLevels()
                );

                intent.putStringArrayListExtra(
                        "targetPrograms",
                        featuredEvent.getTargetPrograms()
                );

                intent.putExtra("eventId",
                        featuredEvent.getEventId());

                startActivity(intent);
            }
        });

        // Bottom navigation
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
    protected void onResume() {
        super.onResume();

        // Refresh home screen whenever user returns
        loadHomeEvents();
    }

    private void loadHomeEvents() {

        // Retrieve all events from SQLite
        ArrayList<Event> allEvents =
                databaseHelper.getAllEvents();

        // Count every event, including past events
        txtTotalEvents.setText(
                String.valueOf(allEvents.size())
        );

        // Get today's date at midnight
        Calendar calendar = Calendar.getInstance();

        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);

        Date today = calendar.getTime();

        // Collect future events
        ArrayList<Event> upcomingEvents = new ArrayList<>();

        for (Event event : allEvents) {

            Date eventDate = parseEventDate(
                    event.getEventDate()
            );

            if (eventDate != null &&
                    !eventDate.before(today)) {

                upcomingEvents.add(event);
            }
        }

        // Sort from nearest to farthest
        Collections.sort(upcomingEvents,
                new Comparator<Event>() {
                    @Override
                    public int compare(Event event1, Event event2) {

                        Date date1 = parseEventDate(
                                event1.getEventDate()
                        );

                        Date date2 = parseEventDate(
                                event2.getEventDate()
                        );

                        return date1.compareTo(date2);
                    }
                });

        // Display nearest event as Featured Event
        if (!upcomingEvents.isEmpty()) {

            featuredEvent = upcomingEvents.get(0);

            txtFeaturedName.setText(
                    featuredEvent.getEventName()
            );

            txtFeaturedCategory.setText(
                    featuredEvent.getEventCategory()
            );

            txtFeaturedDate.setText(
                    "📅 " + featuredEvent.getEventDate()
            );

            txtFeaturedLocation.setText(
                    "📍 " + featuredEvent.getEventLocation()
            );

            txtFeaturedTime.setText(
                    "🕒 " + featuredEvent.getEventTime()
            );

            btnFeaturedDetails.setVisibility(View.VISIBLE);

        } else {

            featuredEvent = null;

            txtFeaturedName.setText("No Upcoming Events");
            txtFeaturedCategory.setText("");
            txtFeaturedDate.setText("");
            txtFeaturedLocation.setText("");
            txtFeaturedTime.setText("");

            btnFeaturedDetails.setVisibility(View.GONE);
        }

        // Display the next two events after Featured Event
        displayUpcomingActivities(upcomingEvents);
    }

    private void displayUpcomingActivities(
            ArrayList<Event> upcomingEvents) {

        // First event after Featured Event
        if (upcomingEvents.size() > 1) {

            Event event1 = upcomingEvents.get(1);

            txtUpcomingName1.setText(
                    event1.getEventName()
            );

            txtUpcomingDate1.setText(
                    event1.getEventDate()
                            + " · "
                            + event1.getEventCategory()
            );

            cardUpcoming1.setVisibility(View.VISIBLE);

        } else {

            cardUpcoming1.setVisibility(View.GONE);
        }

        // Second event after Featured Event
        if (upcomingEvents.size() > 2) {

            Event event2 = upcomingEvents.get(2);

            txtUpcomingName2.setText(
                    event2.getEventName()
            );

            txtUpcomingDate2.setText(
                    event2.getEventDate()
                            + " · "
                            + event2.getEventCategory()
            );

            cardUpcoming2.setVisibility(View.VISIBLE);

        } else {

            cardUpcoming2.setVisibility(View.GONE);
        }
    }

    private Date parseEventDate(String date) {

        try {

            dateFormat.setLenient(false);

            return dateFormat.parse(date);

        } catch (ParseException | NullPointerException e) {

            e.printStackTrace();
            return null;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (isFinishing() && isTaskRoot()) {
            SessionManager.logoutAdmin();
        }
    }
}
