package com.mycalendar.managers;

import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;
import java.io.File;
import java.io.IOException;


import com.mycalendar.models.Calendar;
import com.mycalendar.models.Event;
import com.mycalendar.models.Task;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.databind.ObjectMapper;


public class CalendarManager {

    private static CalendarManager instance;
    private Calendar currentCalendar;
    private List<Task> currentTasks;
    private final ObjectMapper objectMapper;
    private static final String CALENDAR_DIRECTORY = "data/";

    private CalendarManager() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
    }

    public static CalendarManager getInstance() {
        if (instance == null) {
            instance = new CalendarManager();
        }
        return instance;
    }

    public void loadCalendar(String calendarName) {
        File calendarDir = new File(CALENDAR_DIRECTORY + calendarName); // "personal" directory for the default calendar
        if (!calendarDir.exists()) {
            // If the directory doesn't exist, create it
            calendarDir.mkdirs();
        }
    
        File calendarFile = new File(calendarDir, "calendar.json");
    
        if (!calendarFile.exists()) {
            // If the file doesn't exist, create a new empty calendar and save it
            createAndSaveCalendar(calendarFile, calendarName);
        }

        // If the file exists, load the calendar from the file
        try {
            currentCalendar = objectMapper.readValue(calendarFile, Calendar.class);
            currentTasks = loadTasksFromFile(calendarName); // Load tasks if available
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    
    private void createAndSaveCalendar(File calendarFile, String calendarName) {
        // Create a new default calendar (e.g., an empty calendar)
        Calendar currentCalendar = new Calendar(calendarName);
    
        try {
            // Save the new empty calendar to the file
            objectMapper.writeValue(calendarFile, currentCalendar);
    

            File tasksFile = new File(calendarFile.getParent(), "tasks.json");
            if (!tasksFile.exists()) {
                // Create an empty tasks list and save it
                objectMapper.writeValue(tasksFile, new ArrayList<Task>());
            }
    
        } catch (IOException e) {
            e.printStackTrace();
        }
    }    

    public void addEvent(Event event) {
        currentCalendar.addEvent(event);
        saveCalendar(currentCalendar);
    }

    public void addTask(Task task) {
        // Tasks are saved in the calendar's directory under "tasks.json"
        File tasksFile = new File(CALENDAR_DIRECTORY + currentCalendar.getName().toLowerCase(), "tasks.json");
        List<Task> tasks = loadTasksFromFile(currentCalendar.getName().toLowerCase()); // Load existing tasks from the file
        tasks.add(task);

        // Save the updated list of tasks back to the file
        saveTasksToFile(tasksFile, tasks);
    }

    public void saveTasksToFile(File tasksFile, List<Task> tasks) {
        try {
            objectMapper.writeValue(tasksFile, tasks);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void displayCurrentCalendar() {
        List<Event> events = currentCalendar.getEvents();
        
        if (events.isEmpty()) {
            System.out.println("No events found.");
        } else {
            events.sort(Comparator.comparing(Event::getDate));

            for (Event event : events) {
                System.out.println(event);
            }
        }
    }
    
    public void displayTasks() {
        List<Task> tasks = loadTasksFromFile(currentCalendar.getName().toLowerCase());
        if (tasks != null && !tasks.isEmpty()) {
            for (Task task : tasks) {
                System.out.println(task);
            }
        } else {
            System.out.println("No tasks found.");
        }
    }
    
    public void switchCalendar(String calendarName) {
        File calendarDir = new File(CALENDAR_DIRECTORY + calendarName.toLowerCase());
        File calendarFile = new File(calendarDir, "calendar.json");

        // Check if the directory exists, if not, create it
        if (!calendarDir.exists()) {
            calendarDir.mkdirs();
        }

        // If the file doesn't exist, create it and initialize with a default calendar
        if (!calendarFile.exists()) {
            createAndSaveCalendar(calendarFile, calendarName.toLowerCase());
            System.out.println("Calendar created: " + calendarName);
        }

        try {
            currentCalendar = objectMapper.readValue(calendarFile, Calendar.class);
            currentTasks = loadTasksFromFile(calendarName); // Load tasks associated with the calendar
            System.out.println("Switched to calendar: " + calendarName);
        } catch (IOException e) {
            System.err.println("Error loading calendar: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private List<Task> loadTasksFromFile(String calendarName) {
        File tasksFile = new File(CALENDAR_DIRECTORY + calendarName.toLowerCase(), "tasks.json");
        if (tasksFile.exists()) {
            try {
                return objectMapper.readValue(tasksFile, new TypeReference<List<Task>>() {});
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public void saveCalendar(Calendar calendar) {
        // Create the directory for the calendar
        File calendarDir = new File(CALENDAR_DIRECTORY, calendar.getName().toLowerCase());
        if (!calendarDir.exists()) {
            calendarDir.mkdirs(); // Create the directory if it doesn't exist
        }
    
        // Define the file path for the calendar JSON file
        File calendarFile = new File(calendarDir, "calendar.json");
    
        try {
            // Write the calendar object to the JSON file
            objectMapper.writeValue(calendarFile, calendar);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    

    public String getCurrentCalendarName() {
        return currentCalendar.getName();
    }

    public File getCurrentCalendarDir() {
        return new File(CALENDAR_DIRECTORY, currentCalendar.getName().toLowerCase());
    }

    public void listCalendars() {
        File calendarDir = new File(CALENDAR_DIRECTORY);
        File[] directories = calendarDir.listFiles(File::isDirectory);
    
        if (directories != null && directories.length > 0) {
            System.out.println("Available calendars:");
            for (File dir : directories) {
                System.out.println("- " + dir.getName());
            }
        } else {
            System.out.println("No calendars found.");
        }
    }

    public List<Task> getCurrentTasks(){
        return currentTasks;
    }

    public List<Event> getCurrentEvents(){
        return currentCalendar.getEvents();
    }
}