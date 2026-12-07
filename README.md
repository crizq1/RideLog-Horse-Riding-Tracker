# RideLog: General Horse Riding Tracker

RideLog is a Java desktop application built with JavaFX for keeping a simple record of horses and riding sessions. Users can add horses, record general, training, and competition rides, review ride history, and search saved ride entries.

## Features
- Add horses with a name, age, and breed.
- Record a ride's horse, date, duration, discipline, 1–5 rating, and notes.
- Choose a general ride, training ride, or competition ride.
- Add a training focus to a training ride.
- Add an event name and optional placing to a competition ride.
- View the horse list and ride history.
- Search ride summaries and notes; use **Show All** to clear the search.

## Requirements
- Java Development Kit (JDK) 21
- Apache Maven
- JavaFX dependencies are configured in `pom.xml` and are downloaded by Maven.

## Run the application
1. Download or clone this repository.
2. Open the project folder containing `pom.xml` in Apache NetBeans, or open a terminal in that folder.
3. Run the Maven goal:

   ```bash
   mvn javafx:run
   ```

   In NetBeans, you can configure the project's **Run Project** action to execute the goal `javafx:run`, then use the green Run button.

## How to use
1. Open the **Horses** tab and add a horse. Enter its name, age, and breed.
2. Open **Add Ride**, select the horse, and enter the date, duration, discipline, rating, and notes.
3. Choose the ride type. For a training ride, enter a training focus. For a competition ride, enter an event name and, if applicable, a placing.
4. Select **Save Ride**.
5. Open **Ride History** to review entries. Search by horse, discipline, event, or notes; select **Show All** to display all rides again.

## Project structure

```text
src/main/java/com/ridelog/
  Horse.java             Horse information
  Ride.java              General ride information and summary
  TrainingRide.java      Ride subclass with training focus
  CompetitionRide.java   Ride subclass with event and placing
  RideTracker.java       Stores and searches horses and rides
  RideLogApp.java        JavaFX user interface and application entry point
pom.xml                  Maven configuration and JavaFX run plugin
USER_MANUAL.md           Instructions for using the application
IMPLEMENTATION_MANUAL.md Design and implementation details
```

## Important note about data
RideLog currently stores information in memory while the application is running. Entries are not written to a database or file, so the horse and ride lists are cleared when the application closes. This version does not include permanent data storage.

## Author
Individual CSI 2300 course project by Cidra Rizq, Oakland University.
