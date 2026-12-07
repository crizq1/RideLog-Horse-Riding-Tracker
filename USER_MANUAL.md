# RideLog User Manual

## 1. Purpose
RideLog is a desktop riding journal. It allows a rider to enter horse information, record riding sessions, and review or search the ride history.

## 2. Starting the application

**Requirements:** JDK 21 and Maven.

1. Open the RideLog project in Apache NetBeans.
2. Make sure the project is configured to run the Maven goal `javafx:run` (Project Properties → Actions → Run Project, if using the green Run button).
3. Run the project. Alternatively, open a terminal in the project folder—the folder containing `pom.xml`—and run:

   ```bash
   mvn javafx:run
   ```

The RideLog window opens with four tabs: Dashboard, Horses, Add Ride, and Ride History.

## 3. Dashboard
The Dashboard is the starting page. It gives a short introduction and reminds the user to add a horse before recording a ride.

## 4. Add a horse

1. Select the **Horses** tab.
2. Enter the horse's name, age, and breed in the three fields.
3. Select **Add Horse**.
4. The horse appears in the list below the form.

The age must be a whole number and cannot be negative. A name and breed are required. If the age is not a valid whole number or required information is missing, the application displays a message.

## 5. Record a ride

1. Select the **Add Ride** tab.
2. Choose a horse from the Horse drop-down list. Add a horse first if the list is empty.
3. Select the ride date.
4. Enter the duration in minutes. It must be a positive whole number.
5. Select a discipline: Dressage, Jumping, Flatwork, Trail, or Other.
6. Select a rating from 1 to 5.
7. Choose a ride type:
   - **General Ride:** records the standard ride details.
   - **Training Ride:** also records a training focus in the Training focus / Event field. If left blank, the application uses “General training.”
   - **Competition Ride:** records an event name in the Training focus / Event field and an optional placing. If the event name is blank, the application uses “Unnamed event.” If placing is blank, it is stored as 0 (not specified).
8. Enter any additional information in Notes.
9. Select **Save Ride**. A confirmation message appears when the ride is added.

A ride cannot be saved without a selected horse, date, discipline, rating, and valid duration. If the duration or placing is not a whole number, the application displays an error message.

## 6. View and search ride history

1. Select the **Ride History** tab to see the recorded rides.
2. To search, enter a word or phrase and select **Search**. The search checks the ride summary and notes. It is not case-sensitive.
3. Select **Show All** to clear the search field and display all recorded rides again.

## 7. Important limitation
The current version keeps horses and rides in memory only. All entries are lost when the application is closed. Record any information elsewhere if you need to keep it after closing the program.

## 8. Troubleshooting
- **The ride list is empty:** Add a horse and save a ride first.
- **No horse appears in Add Ride:** Add a horse in the Horses tab, then return to Add Ride.
- **A validation message appears:** Check that required fields are completed and numeric fields contain whole numbers. Duration must be greater than zero; horse age cannot be negative.
- **JavaFX runtime components are missing:** Run the Maven goal `javafx:run` instead of a plain Java/exec launch. In NetBeans, configure the Run Project action to use `javafx:run`.
