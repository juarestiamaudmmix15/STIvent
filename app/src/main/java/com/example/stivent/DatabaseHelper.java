package com.example.stivent;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import org.json.JSONArray;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "stivent.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_EVENTS = "events";

    private static final String COL_ID = "id";
    private static final String COL_NAME = "event_name";
    private static final String COL_CATEGORY = "event_category";
    private static final String COL_DATE = "event_date";
    private static final String COL_LOCATION = "event_location";
    private static final String COL_TIME = "event_time";
    private static final String COL_DETAILS = "event_details";
    private static final String COL_LEVELS = "target_levels";
    private static final String COL_PROGRAMS = "target_programs";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String createTable = "CREATE TABLE " + TABLE_EVENTS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NAME + " TEXT NOT NULL, "
                + COL_CATEGORY + " TEXT NOT NULL, "
                + COL_DATE + " TEXT NOT NULL, "
                + COL_LOCATION + " TEXT NOT NULL, "
                + COL_TIME + " TEXT NOT NULL, "
                + COL_DETAILS + " TEXT NOT NULL, "
                + COL_LEVELS + " TEXT NOT NULL, "
                + COL_PROGRAMS + " TEXT NOT NULL"
                + ")";

        db.execSQL(createTable);

        insertSampleEvents(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Database upgrades can be handled here in future versions.
    }

    // Insert an event into SQLite
    private long insertEvent(SQLiteDatabase db, Event event) {

        ContentValues values = new ContentValues();

        values.put(COL_NAME, event.getEventName());
        values.put(COL_CATEGORY, event.getEventCategory());
        values.put(COL_DATE, event.getEventDate());
        values.put(COL_LOCATION, event.getEventLocation());
        values.put(COL_TIME, event.getEventTime());
        values.put(COL_DETAILS, event.getEventDetails());

        values.put(COL_LEVELS,
                new JSONArray(event.getTargetLevels()).toString());

        values.put(COL_PROGRAMS,
                new JSONArray(event.getTargetPrograms()).toString());

        return db.insertOrThrow(TABLE_EVENTS, null, values);
    }

    // Insert the nine original sample events
    private void insertSampleEvents(SQLiteDatabase db) {

        ArrayList<Event> sampleEvents = new ArrayList<>();

        sampleEvents.add(new Event(
                "STI Intramurals",
                "Sports",
                "December 10, 2026",
                "STI Campus",
                "8:00am - 4:30pm",
                "The STI Intramurals is a sports event that allows students to showcase their athletic abilities, teamwork, and sportsmanship through various competitions. It promotes physical fitness, camaraderie, and school spirit among students.",
                allLevels(),
                noProgramRestriction()
        ));

        sampleEvents.add(new Event(
                "BSHM Seminar",
                "Academic",
                "December 15, 2026",
                "STI Campus",
                "9:00am - 11:30am",
                "The BSHM Seminar provides Hospitality Management students with valuable knowledge and insights about the hospitality and tourism industry. It aims to enhance their professional skills and prepare them for future career opportunities.",
                onlyLevel("College"),
                onlyProgram("BSHM")
        ));

        sampleEvents.add(new Event(
                "Teacher's Christmas Program",
                "Social",
                "December 19, 2026",
                "STI Gymnasium",
                "9:00am - 2:30pm",
                "The christmas program is a special celebration organized to recognize and appreciate the dedication and hard work of teachers. It promotes friendship, unity, and stronger relationships among faculty members and staff.",
                allLevels(),
                noProgramRestriction()
        ));

        sampleEvents.add(new Event(
                "Junior High School Activity",
                "Social",
                "December 5, 2026",
                "School Auditorium",
                "9:00am - 12:00nn",
                "The Junior High School Activity Program provides students with opportunities to participate in educational, recreational, and interactive activities. It encourages creativity, confidence, teamwork, and active student participation.",
                onlyLevel("Junior High School"),
                noProgramRestriction()
        ));

        sampleEvents.add(new Event(
                "STIvent Launch",
                "Social",
                "December 1, 2026",
                "School Gym",
                "8:00am - 12:00nn",
                "The STIvent Mock-up Application Launch introduces a proposed digital application designed to make school event information more accessible and organized. It showcases the application's features and demonstrates how technology can improve event management and communication within the STI community.",
                allLevels(),
                noProgramRestriction()
        ));

        sampleEvents.add(new Event(
                "Tagisan ng Talino",
                "Academic",
                "December 12, 2026",
                "School Gymnasium",
                "8:00am - 5:00pm",
                "Tagisan ng Talino is an academic competition that challenges students to demonstrate their knowledge, intelligence, and critical-thinking skills. It promotes academic excellence, confidence, and healthy competition among participants.",
                allLevels(),
                noProgramRestriction()
        ));

        sampleEvents.add(new Event(
                "IT Seminar",
                "Academic",
                "December 15, 2026",
                "School Gymnasium",
                "1:00pm - 3:30pm",
                "The IT Seminar provides Information Technology students with additional knowledge about technological advancements, innovations, and industry trends. It aims to enhance their technical skills and prepare them for future opportunities in the IT industry.",
                onlyLevel("College"),
                onlyProgram("BSIT")
        ));

        sampleEvents.add(new Event(
                "BSTM Christmas Dance Program",
                "Social",
                "January 6, 2027",
                "School Gymnasium",
                "1:00pm - 5:30pm",
                "This event is for BSTM students that are expected to showcase their talent in dancing in the upcoming Christmas.",
                onlyLevel("College"),
                onlyProgram("BSTM")
        ));

        sampleEvents.add(new Event(
                "BSNAME Seminar",
                "Academic",
                "December 14, 2026",
                "School Gymnasium",
                "9:00am - 11:30am",
                "This seminar will help students know the details of their upcoming training and course program for the upcoming year of 2027.",
                onlyLevel("College"),
                onlyProgram("BSNAME")
        ));

        for (Event event : sampleEvents) {
            insertEvent(db, event);
        }
    }

    // Retrieve all saved events
    public ArrayList<Event> getAllEvents() {

        ArrayList<Event> events = new ArrayList<>();

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.query(
                TABLE_EVENTS,
                null,
                null,
                null,
                null,
                null,
                COL_ID + " ASC"
        );

        try {
            while (cursor.moveToNext()) {

                int id = cursor.getInt(
                        cursor.getColumnIndexOrThrow(COL_ID));

                String name = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_NAME));

                String category = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_CATEGORY));

                String date = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_DATE));

                String location = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_LOCATION));

                String time = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_TIME));

                String details = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_DETAILS));

                String levels = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_LEVELS));

                String programs = cursor.getString(
                        cursor.getColumnIndexOrThrow(COL_PROGRAMS));

                Event event = new Event(
                        id,
                        name,
                        category,
                        date,
                        location,
                        time,
                        details,
                        fromJson(levels),
                        fromJson(programs)
                );

                events.add(event);
            }

        } finally {
            cursor.close();
        }

        return events;
    }

    // Add a new event
    public long addEvent(Event event) {

        SQLiteDatabase db = getWritableDatabase();

        return insertEvent(db, event);
    }

    // Update an existing event
    public boolean updateEvent(Event event) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(COL_NAME, event.getEventName());
        values.put(COL_CATEGORY, event.getEventCategory());
        values.put(COL_DATE, event.getEventDate());
        values.put(COL_LOCATION, event.getEventLocation());
        values.put(COL_TIME, event.getEventTime());
        values.put(COL_DETAILS, event.getEventDetails());

        values.put(COL_LEVELS,
                new JSONArray(event.getTargetLevels()).toString());

        values.put(COL_PROGRAMS,
                new JSONArray(event.getTargetPrograms()).toString());

        int rowsUpdated = db.update(
                TABLE_EVENTS,
                values,
                COL_ID + " = ?",
                new String[]{String.valueOf(event.getEventId())}
        );

        return rowsUpdated > 0;
    }

    // Delete an event using its unique ID
    public boolean deleteEvent(int eventId) {

        SQLiteDatabase db = getWritableDatabase();

        int rowsDeleted = db.delete(
                TABLE_EVENTS,
                COL_ID + " = ?",
                new String[]{String.valueOf(eventId)}
        );

        return rowsDeleted > 0;
    }

    // Convert JSON text into an ArrayList
    private ArrayList<String> fromJson(String json) {

        ArrayList<String> list = new ArrayList<>();

        try {
            JSONArray array = new JSONArray(json);

            for (int i = 0; i < array.length(); i++) {
                list.add(array.optString(i));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Target level helpers
    private ArrayList<String> allLevels() {
        ArrayList<String> levels = new ArrayList<>();
        levels.add("Junior High School");
        levels.add("Senior High School");
        levels.add("College");
        return levels;
    }

    private ArrayList<String> onlyLevel(String level) {
        ArrayList<String> levels = new ArrayList<>();
        levels.add(level);
        return levels;
    }

    // Target program helpers
    private ArrayList<String> noProgramRestriction() {
        return new ArrayList<>();
    }

    private ArrayList<String> onlyProgram(String program) {
        ArrayList<String> programs = new ArrayList<>();
        programs.add(program);
        return programs;
    }
}
