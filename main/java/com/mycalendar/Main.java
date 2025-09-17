package com.mycalendar;

import java.util.List;
import java.util.Scanner;

import com.mycalendar.managers.CalendarManager;
import com.mycalendar.models.Calendar;
import com.mycalendar.models.Event;
import com.mycalendar.models.Tag;
import com.mycalendar.models.Task;

import java.util.ArrayList;
import java.io.File;
import java.io.InputStream;
import java.time.LocalDate;


public class Main {

    private static final CalendarManager calendarManager = CalendarManager.getInstance(); // Singleton instance
    private static final InputStream inputStream = System.in;
    private static Scanner scanner = new Scanner(inputStream);
    public static final String DEFAULT_CALENDAR_NAME = "Personal";

    public static void main(String[] args) {
        // Load the default calendar
        calendarManager.loadCalendar(DEFAULT_CALENDAR_NAME);

        boolean running = true;
        while (running) {
            // Display the current calendar name and menu options
            showMenu();
            // Check if the next input is an integer
            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                scanner.nextLine();// Consume newline

                switch (choice) {
                    case 1:
                        createEvent();
                        break;
                    case 2:
                        viewCalendar();
                        break;
                    case 3:
                        createTask();
                        break;
                    case 4:
                        viewTasks();
                        break;
                    case 5:
                        switchCalendar();
                        break;
                    case 6:
                        deleteOption();
                        break;
                    case 7:
                        running = false;
                        scanner.close();
                        System.out.println("Exiting the application...");
                        break;
                    default:
                        System.out.println("Invalid choice, please try again.");
                }
            } else {
                // If the input is not an integer, show an error message and consume the invalid input
                System.out.println("Invalid input, please enter a valid number.");
                scanner.nextLine();
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n==== Calendar App ====");
        System.out.println("Calendar: " + calendarManager.getCurrentCalendarName());
        System.out.println("1. Create Event");
        System.out.println("2. View Current Calendar");
        System.out.println("3. Create Task");
        System.out.println("4. View Tasks");
        System.out.println("5. Switch Calendar");
        System.out.println("6. Delete (Task/Event/Calendar)");
        System.out.println("7. Exit");
        System.out.print("Choose an option: \n");
    }

    private static void createEvent() {
        // Get event title and description
        System.out.println("Enter event title: ");
        String title = scanner.nextLine();

        System.out.println("Enter event description: ");
        String description = scanner.nextLine();
    
        // Get event date and parse it to LocalDate
        LocalDate date = null;
        while (date == null) {
            try {
                System.out.println("Enter event date (YYYY-MM-DD): ");
                String dateInput = scanner.nextLine();
                date = LocalDate.parse(dateInput);
            } catch (Exception e) {
                System.out.println("Invalid date format. Please enter a valid date (YYYY-MM-DD).");
            }
        }
    
        // Get tags input and convert to Tag objects
        System.out.println("Enter tags (comma-separated): ");
        String tagsInput = scanner.nextLine();
    
        // Split the input string into individual tags and create Tag objects
        String[] tagsArray = tagsInput.split(",");
        List<Tag> tags = new ArrayList<>();
    
        for (String tagString : tagsArray) {
            tagString = tagString.trim();
            if (!tagString.isEmpty()) {
                tags.add(new Tag(tagString));  // Create new Tag objects and add to the list
            }
        }
    
        // Create and add event
        Event event = new Event(title, description, date, tags);
    
        // Add event to the current calendar
        calendarManager.addEvent(event);
    
        System.out.println("Event created successfully!");
    }
    

    private static void viewCalendar() {
        System.out.println("\n=== Viewing Calendar: " + calendarManager.getCurrentCalendarName() + " ===\n");
        // Display events in the specified format
        calendarManager.displayCurrentCalendar();
    }

    private static void createTask() {
        System.out.println("Enter task title: ");
        String title = scanner.nextLine();
        System.out.println("Enter task description: ");
        String description = scanner.nextLine();

        // Create and add task
        Task task = new Task(title, description);
        calendarManager.addTask(task);

        System.out.println("Task created successfully!");
    }

    private static void viewTasks() {
        System.out.println("\n=== Viewing Tasks for Calendar: " + calendarManager.getCurrentCalendarName() + " ===\n");
        calendarManager.displayTasks();
    }

    private static void switchCalendar() {
        System.out.println("Enter the name of the calendar to switch to, or to create: ");
        calendarManager.listCalendars();
        String calendarName = scanner.nextLine();

        // Switch to the new calendar
        calendarManager.switchCalendar(calendarName);
    }

    private static void deleteOption() {
        System.out.println("What would you like to delete?");
        System.out.println("1. Task");
        System.out.println("2. Event");
        System.out.println("3. Current Calendar");
        int choice = scanner.nextInt();
        scanner.nextLine();
    
        switch (choice) {
            case 1:
                deleteTask();
                break;
            case 2:
                deleteEvent();
                break;
            case 3:
                deleteCurrentCalendar();
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    private static void deleteTask() {
        List<Task> tasks = calendarManager.getCurrentTasks();
        File tasksDir = new File(calendarManager.getCurrentCalendarDir(), "tasks.json");

        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
    
        System.out.println("Tasks:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    
        System.out.print("Enter the number of the task to delete: ");
        int taskNumber = scanner.nextInt();
        scanner.nextLine(); 
    
        if (taskNumber < 1 || taskNumber > tasks.size()) {
            System.out.println("Invalid task number.");
            return;
        }
    
        tasks.remove(taskNumber - 1); // Remove the selected task
    
        // Save the updated task list to file
        calendarManager.saveTasksToFile(tasksDir ,tasks);
        System.out.println("Task deleted successfully.");
    }

    private static void deleteEvent() {
        List<Event> events = calendarManager.getCurrentEvents();

        if (events.isEmpty()) {
            System.out.println("No events found.");
            return;
        }
    
        System.out.println("Events:");
        for (int i = 0; i < events.size(); i++) {
            System.out.println((i + 1) + ". " + events.get(i));
        }
    
        System.out.println("Enter the number of the event to delete: ");
        int eventNumber = scanner.nextInt();
        scanner.nextLine();
    
        if (eventNumber < 1 || eventNumber > events.size()) {
            System.out.println("Invalid event number.");
            return;
        }
    
        events.remove(eventNumber - 1); // Remove the selected event

        Calendar modCalendar = new Calendar(calendarManager.getCurrentCalendarName(), events);
    
        // Save the updated event list to file
        calendarManager.saveCalendar(modCalendar);
        System.out.println("Event deleted successfully.");
    }
    
    private static void deleteCurrentCalendar() {
        String currentCalendarName = calendarManager.getCurrentCalendarName();
        File calendarDir = calendarManager.getCurrentCalendarDir();
    
        // Check if the current calendar is the default "Personal" calendar
        if (DEFAULT_CALENDAR_NAME.equalsIgnoreCase(currentCalendarName)) {
            System.out.println("The default '" + DEFAULT_CALENDAR_NAME + "' calendar cannot be deleted.");
            return;
        }
    
        System.out.println("Are you sure you want to delete the calendar '" + currentCalendarName + "'? (yes/no)");
        String confirmation = scanner.nextLine().toLowerCase();
    
        if (confirmation.equals("yes")) {
            if (deleteDirectory(calendarDir)) {
                System.out.println("Calendar deleted successfully.");
                calendarManager.loadCalendar(DEFAULT_CALENDAR_NAME); // Switch back to the default calendar
            } else {
                System.out.println("Failed to delete the calendar.");
            }
        } else {
            System.out.println("Deletion canceled.");
        }
    }
    

    private static boolean deleteDirectory(File directory) {
        if (directory.isDirectory()) {
            for (File file : directory.listFiles()) {
                deleteDirectory(file);
            }
        }
        return directory.delete();
    }

}
