# Calendar Management Application

This is a simple calendar management application that allows users to create, edit, and delete calendars, events, and tasks, as well as switch between multiple calendars. The program runs on the command line and uses JSON files for data storage.

## Features
- Create and manage events with titles, descriptions, dates, and tags.
- Create, edit, and delete tasks.
- Manage multiple calendars and switch between them.
- Default `Personal` calendar that cannot be deleted.
- View and edit events and tasks in a user-friendly manner.

---

## Prerequisites
1. **Java**: Ensure Java 8 or later is installed on your system. You can check by running: "java -version"

2. **Gradle Wrapper**: The project includes a Gradle wrapper, so you do not need Gradle installed on your system.

---

## How to Run the Project
1. **Download and Extract**  
   - Download the project as a ZIP file
   - Extract the project folder to your desired location.

2. **Navigate to the Project Directory**  
   Open a terminal (Command Prompt on Windows) and navigate to the project folder.
   
   NOTE: USE THE COMMAND PROMPT ON WINDOWS NOT POWERSHELL

3. **Run the Application**  
   Use the Gradle wrapper to run the application:
   - On **Windows**: "gradlew.bat run"
 
   - On **Mac/Linux**: "./gradlew run"


4. **Start Using the Program**  
   Follow the prompts in the terminal to interact with the application.

---

## Project Structure
- **`src`**: Contains the application source code.
  - `managers`: Classes responsible for managing calendars, tasks, and events.
  - `models`: Models for events, tasks, tags, and calendars.
  - `Main.java`: Entry point of the application.
- **`data`**: Directory where calendar data is stored as JSON files.
- **`gradlew`/`gradlew.bat`**: Gradle wrapper scripts to run the project without requiring a Gradle installation.
- **`gradle`**: Gradle wrapper support files.

---

## Notes
- The default calendar (`Personal`) cannot be deleted for consistency.
- If you encounter issues, ensure your Java installation is properly set up.
- The program is designed for local use and does not include authentication.