package com.example.stivent;

public class Event {

    private String eventName;
    private String eventCategory;
    private String eventDate;
    private String eventLocation;
    private String eventTime;
    private String eventDetails;


    public Event(String eventName, String eventCategory,
                 String eventDate, String eventLocation,
                 String eventTime, String eventDetails) {

        this.eventName = eventName;
        this.eventCategory = eventCategory;
        this.eventDate = eventDate;
        this.eventLocation = eventLocation;
        this.eventTime = eventTime;
        this.eventDetails = eventDetails;
    }

    public String getEventName() {
        return eventName;
    }
    public String getEventCategory() {
        return eventCategory;
    }
    public String getEventDate() {
        return eventDate;
    }
    public String getEventLocation() {
        return eventLocation;
    }
    public String getEventTime() {
        return eventTime; }
    public String getEventDetails() {
        return eventDetails;
    }
}
