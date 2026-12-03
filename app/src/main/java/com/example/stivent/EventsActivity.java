package com.example.stivent;

import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import android.content.Intent;
import android.widget.LinearLayout;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import android.text.Editable;
import android.text.TextWatcher;
import java.util.Locale;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.view.View;
import android.widget.AdapterView;

public class EventsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    EventAdapter eventAdapter;
    ArrayList<Event> eventList;

    EditText editSearch;
    Spinner spinnerSchoolLevel;
    Spinner spinnerProgram;

    String selectedLevel = "All Levels";
    String selectedProgram = "All Strands / Courses";
    String searchText = "";

    String[] schoolLevels = {
            "All Levels",
            "Junior High School",
            "Senior High School",
            "College"
    };

    String[] shsPrograms = {
            "All Strands",
            "Hospitality and Tourism - Culinary Arts (HTCUA)",
            "Hospitality and Tourism - Tourism Operations (HTTO)",
            "Arts, Social Sciences, and Humanities (ASSH)",
            "Business and Entrepreneurship (B&E)",
            "Science, Technology, Engineering, and Mathematics - Engineering, Technology, and Mathematics (STEM-ETM)",
            "ICT Support and Computer Programming Technologies (ICT-SCPT)"
    };

    String[] collegePrograms = {
            "All Courses",
            "Bachelor of Science in Computer Science (BSCS)",
            "Bachelor of Science in Information Technology (BSIT)",
            "Bachelor of Science in Accounting Information System (BSAIS)",
            "Bachelor of Science in Accountancy (BSA)",
            "Bachelor of Science in Hospitality Management (BSHM)",
            "Bachelor of Science in Tourism Management (BSTM)",
            "Bachelor of Science in Naval Architecture and Marine Engineering (BSNAME)",
            "Bachelor of Science in Marine Engineering (BSMarE)",
            "Bachelor of Science in Marine Transportation (BSMT)"
    };

    String[] generalPrograms = {
            "All Strands / Courses"
    };

    String[] jhsPrograms = {
            "Not applicable"
    };


   private ArrayList<String> allLevels() {
        return new ArrayList<>(Arrays.asList(
                "Junior High School",
                "Senior High School",
                "College"
        ));
    }

    private ArrayList<String> onlyLevel(String level) {
        return new ArrayList<>(Arrays.asList(level));
    }

    private ArrayList<String> noProgramRestriction() {
        return new ArrayList<>();
    }

    private ArrayList<String> onlyProgram(String program) {
        return new ArrayList<>(Arrays.asList(program));
    }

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
        editSearch = findViewById(R.id.editSearch);
        spinnerSchoolLevel = findViewById(R.id.spinnerSchoolLevel);
        spinnerProgram = findViewById(R.id.spinnerProgram);

        eventList = new ArrayList<>();
        eventList.add(new Event(
                "STI Intramurals",
                "Sports",
                "December 10, 2026",
                "STI Campus",
                "8:00am - 4:30pm",
                "The STI Intramurals is a sports event that allows students to showcase their athletic abilities, teamwork, and sportsmanship through various competitions. It promotes physical fitness, camaraderie, and school spirit among students.",
                allLevels(),
                noProgramRestriction()
        ));

        eventList.add(new Event(
                "BSHM Seminar",
                "Academic",
                "December 15, 2026",
                "STI Campus",
                "9:00am - 11:30am",
                "The BSHM Seminar provides Hospitality Management students with valuable knowledge and insights about the hospitality and tourism industry. It aims to enhance their professional skills and prepare them for future career opportunities.",
                onlyLevel("College"),
                onlyProgram("BSHM")
        ));

        eventList.add(new Event(
                "Teacher's Christmas Progeram",
                "Social",
                "December 19, 2026",
                "STI Gymnasium",
                "9:00am - 2:30pm",
                "The christmas program is a special celebration organized to recognize and appreciate the dedication and hard work of teachers. It promotes friendship, unity, and stronger relationships among faculty members and staff.",
                allLevels(),
                noProgramRestriction()
        ));

        eventList.add(new Event(
                "Junior HighSchool Activity",
                "Social",
                "December 5, 2026",
                "School Auditorium",
                "9:00am - 12:00nn",
                "The Junior High School Activity Program provides students with opportunities to participate in educational, recreational, and interactive activities. It encourages creativity, confidence, teamwork, and active student participation.",
                onlyLevel("Junior High School"),
                noProgramRestriction()
        ));

        eventList.add(new Event(
                "STIvent Launch",
                "Social",
                "December 1, 2026",
                "School Gym",
                "8:00am - 12:00nn",
                "The STIvent Mock-up Application Launch introduces a proposed digital application designed to make school event information more accessible and organized. It showcases the application's features and demonstrates how technology can improve event management and communication within the STI community.",
                allLevels(),
                noProgramRestriction()
        ));

        eventList.add(new Event(
                "Tagisan ng Talino",
                "Academic",
                "December 12, 2026",
                "School Gymnasium",
                "8:00am - 5:00pm",
                "Tagisan ng Talino is an academic competition that challenges students to demonstrate their knowledge, intelligence, and critical-thinking skills. It promotes academic excellence, confidence, and healthy competition among participants.",
                allLevels(),
                noProgramRestriction()
        ));

        eventList.add(new Event(
                "IT Seminar",
                "Academic",
                "December 15, 2026",
                "School Gymnasium",
                "1:00pm - 3:30pm",
                "The IT Seminar provides Information Technology students with additional knowledge about technological advancements, innovations, and industry trends. It aims to enhance their technical skills and prepare them for future opportunities in the IT industry.",
                onlyLevel("College"),
                onlyProgram("BSIT")
        ));

        eventList.add(new Event(
                "BSHM Christmas Dance Program",
                "Social",
                "January 6, 2027",
                "School Gymnasium",
                "1:00pm - 5:30pm",
                "This event is for BSTM students that are expected to showcase their talent in dancing in the upcoming Christmas.",
                onlyLevel("College"),
                onlyProgram("BSTM")

        ));

        eventList.add(new Event(
                "BSNAME Seminar",
                "Academic",
                "December 14, 2026",
                "School Gymnasium",
                "9:00am - 11:30am",
                "This seminar will help students know the details of their upcoming training and course program for the upcoming year of 2027.",
                onlyLevel("College"),
                onlyProgram("BSNAME")
        ));


        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        eventAdapter = new EventAdapter(eventList);
        recyclerView.setAdapter(eventAdapter);


        ArrayAdapter<String> levelAdapter = new ArrayAdapter<>(
               this,           android.R.layout.simple_spinner_item,
                schoolLevels
        );

        levelAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerSchoolLevel.setAdapter(levelAdapter);

        updateProgramOptions();

spinnerSchoolLevel.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        selectedLevel = schoolLevels[position];
                        updateProgramOptions();
                        filterEvents();
                    }

@Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                }
        );

        spinnerProgram.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

@Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        selectedProgram = parent.getItemAtPosition(position).toString();
                        filterEvents();
                    }

@Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                }
        );

        editSearch.addTextChangedListener(new TextWatcher() {

@Override
            public void beforeTextChanged(
                    CharSequence s,
                    int start,
                    int count,
                    int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s,
                    int start,
                    int before,
                    int count) {

                searchText = s.toString();
                filterEvents();
            }

@Override
            public void afterTextChanged(Editable s) {
            }
        });

        filterEvents();
    }

    private void updateProgramOptions() {

        String[] programs;

       if (selectedLevel.equals("Senior High School")) {
            programs = shsPrograms;
        } else if (selectedLevel.equals("College")) {
            programs = collegePrograms;
        } else if (selectedLevel.equals("Junior High School")) {
            programs = jhsPrograms;
        } else {
            programs = generalPrograms;
        }

        ArrayAdapter<String> programAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                programs
        );

programAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerProgram.setAdapter(programAdapter);
        selectedProgram = programs[0];
    }

    private void filterEvents() {

        ArrayList<Event> filteredList = new ArrayList<>();

for (Event event : eventList) {

            boolean matchesLevel =
        selectedLevel.equals("All Levels")
        || event.getTargetLevels().contains(selectedLevel);

            boolean matchesProgram = true;

if (selectedLevel.equals("Senior High School")
                    && !selectedProgram.equals("All Strands")) {

                String programCode = getProgramCode(selectedProgram);

                matchesProgram =
        event.getTargetPrograms().isEmpty()
        || event.getTargetPrograms().contains(programCode);
            }

if (selectedLevel.equals("College")
                    && !selectedProgram.equals("All Courses")) {

                String programCode = getProgramCode(selectedProgram);

                         matchesProgram =
                         event.getTargetPrograms().isEmpty();
                         event.getTargetPrograms().contains(programCode);
            }

boolean matchesSearch =
        event.getEventName().toLowerCase(Locale.ROOT).contains(searchText.toLowerCase(Locale.ROOT))
        || event.getEventCategory().toLowerCase(Locale.ROOT).contains(searchText.toLowerCase(Locale.ROOT))
        || event.getEventDate().toLowerCase(Locale.ROOT).contains(searchText.toLowerCase(Locale.ROOT))
        || event.getEventLocation().toLowerCase(Locale.ROOT).contains(searchText.toLowerCase(Locale.ROOT))
        || event.getEventDetails().toLowerCase(Locale.ROOT).contains(searchText.toLowerCase(Locale.ROOT));

if (matchesLevel && matchesProgram && matchesSearch) {
                filteredList.add(event);
            }
        }

        eventAdapter.updateList(filteredList);
    }

    private String getProgramCode(String programName) {

        int start = programName.lastIndexOf("(");
        int end = programName.lastIndexOf(")");

        if (start >= 0 && end > start) {
            return programName.substring(start + 1, end);
        }

        return "";

    }
}