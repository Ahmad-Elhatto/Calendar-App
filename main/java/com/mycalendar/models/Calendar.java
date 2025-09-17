package com.mycalendar.models;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Calendar {

    private String name;
    private List<Event> events;


    public Calendar(String name) {
        this.name = name;
        this.events = new ArrayList<>();
    }

    // Constructor to match the JSON structure
    @JsonCreator
    public Calendar(@JsonProperty("name") String name, @JsonProperty("events") List<Event> events) {
        this.name = name;
        this.events = events;
    }

    public String getName() {
        return name;
    }

    public List<Event> getEvents() {
        return events;
    }

    public void addEvent(Event event) {
        events.add(event);
    }

    @Override
    public String toString() {
        return String.format("Calendar{name='%s', events=%s}", name, events);
    }
}
