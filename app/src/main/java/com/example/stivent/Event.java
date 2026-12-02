
package com.example.stivent;

public class Event {

    private String eventName;
    private String eventCategory;
    private String eventDate;
    private String eventLocation;
    private String eventTime;
    private String eventDetails;

    private ArrayList<String> targetLevels;
    private ArrayList<String> targetPrograms;


    public Event(String eventName, String eventCategory,
                 String eventDate, String eventLocation,
                 String eventTime, String eventDetails, ArrayList<String> targetLevels,
                 ArrayList<String> targetPrograms) {

        this.eventName = eventName;
        this.eventCategory = eventCategory;
        this.eventDate = eventDate;
        this.eventLocation = eventLocation;
        this.eventTime = eventTime;
        this.eventDetails = eventDetails;
        this.targetLevels = targetLevels;
        this.targetPrograms = targetPrograms;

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
        return eventTime;
    }
    public String getEventDetails() {
        return eventDetails;}
    }
   public ArrayList<String> getTargetLevels() {
        return targetLevels;
    }
 public ArrayList<String> getTargetPrograms() {
        return targetPrograms;
    }
}

