package com.example.stivent;

import android.os.Bundle;
import android.content.Intent;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import java.util.ArrayList;
import java.util.Locale;

public class EventsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    EventAdapter eventAdapter;
    ArrayList<Event> eventList;

    EditText editSearch;

    ChipGroup chipGroupLevel;
    ChipGroup chipGroupProgram;
    ChipGroup chipGroupCategory;

    TextView txtCourseFull;

    private DatabaseHelper databaseHelper;

    String selectedLevel = "All Levels";
    String selectedProgram = "All Strands / Courses";
    String selectedCategory = "All Categories";
    String searchText = "";

    // SCHOOL LEVELS
    String[] schoolLevels = {
            "All Levels",
            "Junior High School",
            "Senior High School",
            "College"
    };

    // EVENT CATEGORIES
    String[] eventCategories = {
            "All Categories",
            "Academic",
            "Sports",
            "Health",
            "Seminar",
            "Cultural",
            "Entertainment",
            "Technology",
            "Community Service",
            "Others"
    };

    // SENIOR HIGH SCHOOL PROGRAMS
    String[] shsPrograms = {
            "All Strands",
            "Hospitality and Tourism - Culinary Arts (HTCUA)",
            "Hospitality and Tourism - Tourism Operations (HTTO)",
            "Arts, Social Sciences, and Humanities (ASSH)",
            "Business and Entrepreneurship (B&E)",
            "Science, Technology, Engineering, and Mathematics - Engineering, Technology, and Mathematics (STEM-ETM)",
            "ICT Support and Computer Programming Technologies (ICT-SCPT)"
    };

    // COLLEGE PROGRAMS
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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_events);

        databaseHelper = new DatabaseHelper(this);

        BottomNavigationView bottomNav =
                findViewById(R.id.bottom_navigation);

        bottomNav.setSelectedItemId(R.id.nav_events);

        bottomNav.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_events) {
                return true;

            } else if (id == R.id.nav_home) {
                startActivity(new Intent(this, MainActivity.class));
                overridePendingTransition(0, 0);
                return true;

            } else if (id == R.id.nav_about) {
                startActivity(new Intent(this, AboutActivity.class));
                overridePendingTransition(0, 0);
                return true;
            }

            return false;
        });

        // INITIALIZE VIEWS
        recyclerView = findViewById(R.id.recyclerView);
        editSearch = findViewById(R.id.editSearch);

        chipGroupLevel = findViewById(R.id.chipGroupLevel);
        chipGroupProgram = findViewById(R.id.chipGroupProgram);
        chipGroupCategory = findViewById(R.id.chipGroupCategory);

        txtCourseFull = findViewById(R.id.txtCourseFull);

        eventList = new ArrayList<>();

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        eventAdapter = new EventAdapter(eventList);
        recyclerView.setAdapter(eventAdapter);

        // SETUP FILTERS
        setupLevelChips();
        setupCategoryChips();

        // SEARCH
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
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadEvents();
    }

    // LOAD EVENTS
    private void loadEvents() {

        eventList.clear();

        eventList.addAll(databaseHelper.getAllEvents());

        filterEvents();
    }

    // CREATE CHIP
    private Chip createChip(ChipGroup parent, String label) {

        Chip chip = (Chip) LayoutInflater.from(this)
                .inflate(R.layout.item_chip, parent, false);

        chip.setId(View.generateViewId());
        chip.setText(label);

        return chip;
    }

    // SETUP SCHOOL LEVEL CHIPS
    private void setupLevelChips() {

        for (String level : schoolLevels) {

            Chip chip = createChip(chipGroupLevel, level);

            chip.setOnCheckedChangeListener((button, isChecked) -> {

                if (isChecked) {

                    selectedLevel = level;

                    updateProgramOptions();

                    filterEvents();
                }
            });

            chipGroupLevel.addView(chip);
        }

        ((Chip) chipGroupLevel.getChildAt(0)).setChecked(true);
    }

    // SETUP CATEGORY CHIPS
    private void setupCategoryChips() {

        chipGroupCategory.removeAllViews();

        for (String category : eventCategories) {

            Chip chip = createChip(chipGroupCategory, category);

            chip.setOnCheckedChangeListener((button, isChecked) -> {

                if (isChecked) {

                    selectedCategory = category;

                    filterEvents();
                }
            });

            chipGroupCategory.addView(chip);
        }

        // DEFAULT CATEGORY
        selectedCategory = eventCategories[0];

        ((Chip) chipGroupCategory.getChildAt(0)).setChecked(true);
    }

    // UPDATE PROGRAM OPTIONS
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

        chipGroupProgram.removeAllViews();

        for (int i = 0; i < programs.length; i++) {

            String fullName = programs[i];

            String code = getProgramCode(fullName);

            String label = (i == 0 || code.isEmpty())
                    ? fullName
                    : code;

            Chip chip = createChip(chipGroupProgram, label);

            chip.setOnCheckedChangeListener((button, isChecked) -> {

                if (isChecked) {

                    selectedProgram = fullName;

                    showFullCourseName(
                            label.equals(fullName) ? "" : fullName
                    );

                    filterEvents();
                }
            });

            chipGroupProgram.addView(chip);
        }

        selectedProgram = programs[0];

        showFullCourseName("");

        ((Chip) chipGroupProgram.getChildAt(0)).setChecked(true);
    }

    // DISPLAY FULL COURSE NAME
    private void showFullCourseName(String fullName) {

        txtCourseFull.setText(fullName);

        txtCourseFull.setVisibility(
                fullName.isEmpty() ? View.GONE : View.VISIBLE
        );
    }

    // FILTER EVENTS
    private void filterEvents() {

        ArrayList<Event> filteredList = new ArrayList<>();

        for (Event event : eventList) {

            // SCHOOL LEVEL FILTER
            boolean matchesLevel =
                    selectedLevel.equals("All Levels")
                            || event.getTargetLevels().contains(selectedLevel);

            // PROGRAM FILTER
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
                        event.getTargetPrograms().isEmpty()
                                || event.getTargetPrograms().contains(programCode);
            }

            // CATEGORY FILTER
            String eventCategory = event.getEventCategory() == null
                    ? ""
                    : event.getEventCategory().trim();

            boolean matchesCategory =
                    selectedCategory.equals("All Categories")
                            || eventCategory.equalsIgnoreCase(selectedCategory);

            // SEARCH FILTER
            String search = searchText.toLowerCase(Locale.ROOT);

            boolean matchesSearch =
                    event.getEventName().toLowerCase(Locale.ROOT)
                            .contains(search)

                            || eventCategory.toLowerCase(Locale.ROOT)
                            .contains(search)

                            || event.getEventDate().toLowerCase(Locale.ROOT)
                            .contains(search)

                            || event.getEventLocation().toLowerCase(Locale.ROOT)
                            .contains(search)

                            || event.getEventDetails().toLowerCase(Locale.ROOT)
                            .contains(search);

            // COMBINE ALL FILTERS
            if (matchesLevel
                    && matchesProgram
                    && matchesCategory
                    && matchesSearch) {

                filteredList.add(event);
            }
        }

        eventAdapter.updateList(filteredList);
    }

    // GET PROGRAM CODE
    private String getProgramCode(String programName) {

        int start = programName.lastIndexOf("(");
        int end = programName.lastIndexOf(")");

        if (start >= 0 && end > start) {

            return programName.substring(start + 1, end);
        }

        return "";
    }
}
