package com.mycalendar.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Task {

    private String title;
    private String description;

    @JsonCreator
    public Task(@JsonProperty("title") String title,  @JsonProperty("description") String description) {
        this.title = title;
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return String.format("Task: title: '%s'\ndesc: '%s'\n\n<><><><><><><><><><><><><><><><><><>\n", title, description);
    }
}
