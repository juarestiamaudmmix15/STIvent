
package com.example.stivent;

public class Event {

    private String eventName;
    private String eventCategory;
    private String eventDate;
    private String eventLocation;
    private String eventTime;


    public Event(String eventName, String eventCategory,
                 String eventDate, String eventLocation,
                 String eventTime) {

        this.eventName = eventName;
        this.eventCategory = eventCategory;
        this.eventDate = eventDate;
        this.eventLocation = eventLocation;
        this.eventTime = eventTime;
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
        return eventTime;
    }
}
