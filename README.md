# Calendar App

This calendar application is a versatile tool designed to help users efficiently manage their personal and professional commitments. It's built with custom features to help you plan and organize activities, providing a way to balance daily responsibilities. The program runs on the command line and uses JSON files for data storage.

## 🎯 **Project Scope & Target Market**

This project was initiated to solve a universal challenge: managing multiple commitments. The application provides a tool and an interface for individuals to efficiently manage events and balance their professional and personal lives.

The target market includes:
* **Professionals**: They need a reliable tool for managing meetings, tasks, and work-related events.
* **Families**: They require an efficient way to manage family-related events and schedules.
* **Students**: For organizing study schedules, exam dates, and class events.
* **General Users**: Anyone who wants an organized approach to daily activities.

***

## ✨ **Key Features**

The system includes a variety of functional features for event and task management:
* **Event Management**: Users can create, edit, and delete events as necessary.
* **Recurring Events**: The app allows users to set events to repeat on specific days or intervals (e.g., daily, weekly, yearly).
* **Task List Management**: Users can add tasks with no specific date and mark them as completed.
* **Multiple Calendar Support**: The app allows users to create and manage multiple calendars for different purposes.
* **Event Tagging**: Events can be tagged with custom labels for structured categorization (e.g., "Work," "Family").
* **Data Persistence**: All calendars and tasks are saved to local JSON files, so data is not lost between sessions.
* **Command Line Interface**: The program is run from the command line, providing a straightforward user interface.

***

## 🗺️ **Diagrams**

## 🗺️ **Diagrams**
This section provides a visual overview of the system's architecture, including its use cases, processes, and internal structure.

### **Use Case Diagram**
The use case diagram outlines the primary interactions between the **User** and the **Calendar App**. It visually represents the system's functionality from a user's perspective, showing all possible actions they can take. 

<img src="assets/diagrams/UseCaseDiagram.png" width="800" alt="Use Case Diagram">

### **Activity Diagram**

<img src="assets/diagrams/ActivityDiagram.png" width="800" alt="Use Case Diagram">

### **Class Diagram**

<img src="assets/diagrams/ClassDiagram.png" width="800" alt="Use Case Diagram">


## ⚙️ **Prerequisites and How to Run**

1.  **Java**: Ensure Java 8 or a later version is installed on your system.
2.  **Clone the Repository**:
    ```bash
    git clone git@github.com:Ahmad-Elhatto/Calendar-App.git
    ```
3.  **Navigate to the Project Directory**: Open a terminal and move into the project folder.
    ```bash
    cd Calendar-App
    ```
4.  **Run the Application**: The project includes a Gradle wrapper, so you do not need Gradle installed on your system. Use the appropriate wrapper script to run the application:
    * **On Windows**: `gradlew.bat run`
    * **On Mac/Linux**: `./gradlew run`

***

## 📂 **Project Structure**

* **`src`**: Contains the application's source code.
    * `managers`: Classes responsible for managing calendars, tasks, and events.
    * `models`: Models for events, tasks, tags, and calendars.
    * `Main.java`: The entry point of the application.
* **`data`**: Directory where all calendar data is stored in JSON format.
* **`gradlew` / `gradlew.bat`**: Gradle wrapper scripts for running the project without a Gradle installation.
* **`gradle`**: Contains Gradle wrapper support files.
* **`.gitignore`**: Specifies which files and directories should be ignored by Git.

***

## 📝 **Notes**

* The default calendar (`Personal`) cannot be deleted for consistency.
* The program is designed for local, single-user use and does not include authentication.
* The application is a command-line program, not a graphical user interface (GUI).