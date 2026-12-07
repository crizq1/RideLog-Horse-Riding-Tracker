# RideLog Implementation Manual

## 1. Overview
RideLog is implemented as a Java desktop application using JavaFX for its graphical user interface and Maven for project configuration and dependency management. The code is organized in the `com.ridelog` package. The design separates horse data, ride data, ride management, and the user interface into individual classes.

## 2. Class design

### `Horse`
Represents a horse stored in the rider's list.
- **Fields:** `name` (`String`), `age` (`int`), `breed` (`String`).
- **Constructor:** initializes the three fields.
- **Methods:** `getName()`, `getAge()`, `getBreed()`, and `toString()`.
- `toString()` returns a readable horse label containing its name, breed, and age. This label is used in the JavaFX horse list and selector.

### `Ride`
Represents a general riding session and is the parent class for specialized ride types.
- **Fields:** `date` (`LocalDate`), `duration` (`int` minutes), `discipline` (`String`), `rating` (`int`), `notes` (`String`), and `horse` (`Horse`).
- **Methods:** getters for the ride fields, `getSummary()`, and `toString()`.
- `getSummary()` creates a concise description containing the date, horse, discipline, duration, and rating. `toString()` adds notes when they are present.

### `TrainingRide extends Ride`
Represents a ride with an additional training objective.
- **Additional field:** `trainingFocus` (`String`).
- **Methods:** constructor, `getTrainingFocus()`, and an overridden `getSummary()`.
- The constructor calls `super(...)` to initialize the common ride information in `Ride`. The overridden summary appends the training focus.

### `CompetitionRide extends Ride`
Represents a competition or show ride.
- **Additional fields:** `eventName` (`String`) and `placing` (`int`).
- **Methods:** constructor, `getEventName()`, `getPlacing()`, and an overridden `getSummary()`.
- The constructor calls `super(...)` for common ride information. The overridden summary appends the event name and placing.

### `RideTracker`
Manages the application's data collections.
- **Fields:** `ArrayList<Horse> horses` and `ArrayList<Ride> rides`.
- **Methods:** `addHorse()`, `addRide()`, `getHorses()`, `getRides()`, and `searchRides()`.
- The getter methods return new `ArrayList` copies, so callers receive list snapshots rather than direct access to the tracker's internal list objects.
- `searchRides(term)` converts the search term and searchable ride text to lowercase and checks whether the term appears in the ride summary or notes. It returns the matching rides.

### `RideLogApp`
The JavaFX application class and user interface.
- Extends `javafx.application.Application`.
- Holds a `RideTracker`, JavaFX list views for horses and rides, a horse selector, and a search field.
- `start(Stage)` creates the application window and four tabs.
- `dashboardTab()`, `horsesTab()`, `addRideTab()`, and `historyTab()` build the content for each tab.
- `refreshLists()` refreshes the horse list, horse selector, and ride history from the tracker.
- `showAlert()` displays informational or validation messages.
- `main()` launches the JavaFX application.

## 3. User interface and event flow

1. **Dashboard:** introductory page with basic instructions.
2. **Horses:** collects horse name, age, and breed. The Add Horse button validates the input, creates a `Horse`, passes it to `RideTracker.addHorse()`, clears the fields, and refreshes the displayed lists.
3. **Add Ride:** collects ride details. The Save Ride button checks that a horse is selected and required fields are completed, parses numeric values, and creates the correct ride object based on the selected ride type. The object is passed to `RideTracker.addRide()`, after which the form is partly cleared and the lists are refreshed.
4. **Ride History:** displays the rides returned by `RideTracker.getRides()`. Search calls `RideTracker.searchRides()` and replaces the displayed list with the matches. Show All clears the query and refreshes the complete list.

## 4. Object-oriented programming concepts

- **Encapsulation:** class fields are private and are accessed through public getter methods.
- **Inheritance:** `TrainingRide` and `CompetitionRide` extend `Ride`, reusing its common fields and behavior.
- **Method overriding:** both subclasses override `getSummary()` to include their specialized information.
- **Polymorphism:** `RideTracker` stores ride objects in an `ArrayList<Ride>`. The list can hold `Ride`, `TrainingRide`, and `CompetitionRide` objects. When a ride's `getSummary()` method is called, Java uses the object's actual class implementation.
- **Composition/association:** each `Ride` refers to a `Horse` object, connecting a riding session to the horse used.

## 5. Data structures and storage
The application uses `ArrayList<Horse>` and `ArrayList<Ride>` for its in-memory collections. This makes it possible to add entries, retrieve the current lists, and iterate through rides during searching. The current implementation does not use a database or file-based persistence. Data exists only while the application process is running and is lost when the application closes.

## 6. Input validation and error handling
The GUI checks for a non-empty horse name and breed, a non-negative whole-number horse age, a selected horse, a selected date, a selected discipline, a selected rating, and a positive whole-number ride duration. Competition placing must be a whole number if entered. Invalid numeric input is caught with `NumberFormatException` and reported through an alert. Other missing or invalid required fields are reported with alerts before the object is added.

## 7. Build and execution
The project uses Maven, with dependencies and the JavaFX Maven run configuration declared in `pom.xml`. Use JDK 21 and run the project with:

```bash
mvn javafx:run
```

In NetBeans, the **Run Project** action can be configured to execute the Maven goal `javafx:run`. This is important because launching the main class with a plain Java execution action may not place the JavaFX runtime modules on the launch path.

## 8. Current scope and possible future improvements
The implemented scope includes horse entry, general/training/competition ride entry, ride history, and text search. Possible future enhancements include saving records to a file or database, editing and deleting entries, more advanced filtering and sorting, and reporting riding statistics. These are not included in the current version.
