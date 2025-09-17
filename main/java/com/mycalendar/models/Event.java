package com.mycalendar.models;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Event {

    private String title;
    private String description;
    private LocalDate date;
    private List<Tag> tags;


    @JsonCreator
    public Event(
        @JsonProperty("title") String title, 
        @JsonProperty("description") String description, 
        @JsonProperty("date") LocalDate date,
        @JsonProperty("tags") List<Tag> tags) {
        
        this.title = title;
        this.description = description;
        this.date = date;
        this.tags = tags != null ? tags : null;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDate() {
        return date;
    }

    public List<Tag> getTags() {
        return tags;
    }

    public void setTags(List<Tag> tags) {
        this.tags = tags;
    }

    @Override
    public String toString() {
        String tagsString = (tags != null && !tags.isEmpty()) ? "Tags: " + String.join(", ", tags.toString()) : "No tags";
        return String.format("Event: title: '%s' - date: %s\ndesc: '%s'\nTags: %s\n\n<><><><><><><><><><><><><><><><><><>\n", title, date, description, tagsString);
    }

}
