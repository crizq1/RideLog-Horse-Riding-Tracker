package com.ridelog;

import java.time.LocalDate;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

/** Main JavaFX application and user interface for RideLog. */
public class RideLogApp extends Application {
    private final RideTracker tracker = new RideTracker();
    private final ListView<Horse> horseList = new ListView<>();
    private final ListView<Ride> rideList = new ListView<>();
    private final ComboBox<Horse> horseChoice = new ComboBox<>();
    private final TextField searchField = new TextField();

    @Override
    public void start(Stage stage) {
        stage.setTitle("RideLog | Horse Riding Tracker");

        Label heading = new Label("RideLog");
        heading.setStyle("-fx-font-size: 30px; -fx-font-weight: bold; -fx-text-fill: #253b32;");
        Label subtitle = new Label("Your riding sessions, organized in one place");
        subtitle.setStyle("-fx-font-size: 13px; -fx-text-fill: #66756d;");

        VBox header = new VBox(4, heading, subtitle);
        header.setPadding(new Insets(22, 24, 16, 24));
        header.setStyle("-fx-background-color: #edf3ee;");

        TabPane tabs = new TabPane();
        tabs.getTabs().addAll(
                new Tab("Dashboard", dashboardTab()),
                new Tab("Horses", horsesTab()),
                new Tab("Add Ride", addRideTab()),
                new Tab("Ride History", historyTab())
        );
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        BorderPane root = new BorderPane();
        root.setTop(header);
        root.setCenter(tabs);
        root.setStyle("-fx-background-color: #f8faf8;");

        stage.setScene(new Scene(root, 900, 650));
        stage.show();
        refreshLists();
    }

    private VBox dashboardTab() {
        Label welcome = new Label("Welcome to your riding journal");
        welcome.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");
        Label info = new Label("Use the tabs above to add horses, record rides, and review your riding history.");
        info.setWrapText(true);
        VBox card = new VBox(12, welcome, info,
                new Label("Getting started: add a horse first, then use Add Ride to record a session."));
        card.setPadding(new Insets(28));
        card.setMaxWidth(650);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 12; "
                + "-fx-border-color: #dce5dd; -fx-border-radius: 12;");
        VBox page = new VBox(card);
        page.setPadding(new Insets(28));
        return page;
    }

    private VBox horsesTab() {
        TextField name = new TextField();
        name.setPromptText("Horse name");
        TextField age = new TextField();
        age.setPromptText("Age");
        TextField breed = new TextField();
        breed.setPromptText("Breed");

        Button add = new Button("Add Horse");
        add.setOnAction(event -> {
            try {
                String horseName = name.getText().trim();
                String horseBreed = breed.getText().trim();
                int horseAge = Integer.parseInt(age.getText().trim());
                if (horseName.isEmpty() || horseBreed.isEmpty() || horseAge < 0) {
                    showAlert("Please enter a name, a valid age, and a breed.");
                    return;
                }
                tracker.addHorse(new Horse(horseName, horseAge, horseBreed));
                name.clear(); age.clear(); breed.clear();
                refreshLists();
            } catch (NumberFormatException ex) {
                showAlert("Age must be a whole number.");
            }
        });

        HBox form = new HBox(10, name, age, breed, add);
        form.setAlignment(Pos.CENTER_LEFT);
        horseList.setPrefHeight(360);
        VBox page = new VBox(16, new Label("Manage Horses"), form, horseList);
        page.setPadding(new Insets(24));
        return page;
    }

    private VBox addRideTab() {
        DatePicker date = new DatePicker(LocalDate.now());
        TextField duration = new TextField();
        duration.setPromptText("Duration (minutes)");
        ComboBox<String> discipline = new ComboBox<>(
                FXCollections.observableArrayList("Dressage", "Jumping", "Flatwork", "Trail", "Other"));
        discipline.setPromptText("Discipline");
        ComboBox<Integer> rating = new ComboBox<>(
                FXCollections.observableArrayList(1, 2, 3, 4, 5));
        rating.setPromptText("Rating (1–5)");
        TextArea notes = new TextArea();
        notes.setPromptText("Ride notes");
        notes.setPrefRowCount(3);
        ComboBox<String> type = new ComboBox<>(
                FXCollections.observableArrayList("General Ride", "Training Ride", "Competition Ride"));
        type.setValue("General Ride");
        TextField extra = new TextField();
        extra.setPromptText("Training focus OR event name");
        TextField placing = new TextField();
        placing.setPromptText("Competition placing (optional)");

        Button save = new Button("Save Ride");
        save.setOnAction(event -> {
            try {
                Horse selectedHorse = horseChoice.getValue();
                if (selectedHorse == null) {
                    showAlert("Add and select a horse before saving a ride.");
                    return;
                }
                if (date.getValue() == null || discipline.getValue() == null || rating.getValue() == null) {
                    showAlert("Please complete the date, discipline, and rating.");
                    return;
                }
                int minutes = Integer.parseInt(duration.getText().trim());
                if (minutes <= 0) {
                    showAlert("Duration must be greater than zero.");
                    return;
                }
                String kind = type.getValue();
                Ride ride;
                if ("Training Ride".equals(kind)) {
                    ride = new TrainingRide(date.getValue(), minutes, discipline.getValue(),
                            rating.getValue(), notes.getText(), selectedHorse,
                            extra.getText().isBlank() ? "General training" : extra.getText().trim());
                } else if ("Competition Ride".equals(kind)) {
                    int place = placing.getText().isBlank() ? 0 : Integer.parseInt(placing.getText().trim());
                    ride = new CompetitionRide(date.getValue(), minutes, discipline.getValue(),
                            rating.getValue(), notes.getText(), selectedHorse,
                            extra.getText().isBlank() ? "Unnamed event" : extra.getText().trim(), place);
                } else {
                    ride = new Ride(date.getValue(), minutes, discipline.getValue(),
                            rating.getValue(), notes.getText(), selectedHorse);
                }
                tracker.addRide(ride);
                duration.clear(); notes.clear(); extra.clear(); placing.clear();
                refreshLists();
                showAlert("Ride saved successfully.");
            } catch (NumberFormatException ex) {
                showAlert("Enter a valid whole number for duration and placing.");
            }
        });

        GridPane form = new GridPane();
        form.setHgap(12); form.setVgap(12);
        form.addRow(0, new Label("Horse"), horseChoice);
        form.addRow(1, new Label("Date"), date);
        form.addRow(2, new Label("Duration"), duration);
        form.addRow(3, new Label("Discipline"), discipline);
        form.addRow(4, new Label("Rating"), rating);
        form.addRow(5, new Label("Ride type"), type);
        form.addRow(6, new Label("Training focus / Event"), extra);
        form.addRow(7, new Label("Placing"), placing);
        form.addRow(8, new Label("Notes"), notes);
        VBox page = new VBox(16, new Label("Record a Riding Session"), form, save);
        page.setPadding(new Insets(24));
        return page;
    }

    private VBox historyTab() {
        searchField.setPromptText("Search by horse, discipline, event, or notes...");
        Button search = new Button("Search");
        Button showAll = new Button("Show All");
        search.setOnAction(event -> rideList.setItems(
                FXCollections.observableArrayList(tracker.searchRides(searchField.getText()))));
        showAll.setOnAction(event -> {
            searchField.clear();
            refreshLists();
        });
        HBox tools = new HBox(10, searchField, search, showAll);
        rideList.setPrefHeight(420);
        VBox page = new VBox(14, new Label("Ride History"), tools, rideList);
        page.setPadding(new Insets(24));
        return page;
    }

    /** Refreshes the UI lists and horse selector from the tracker data. */
    private void refreshLists() {
        horseList.setItems(FXCollections.observableArrayList(tracker.getHorses()));
        horseChoice.setItems(FXCollections.observableArrayList(tracker.getHorses()));
        rideList.setItems(FXCollections.observableArrayList(tracker.getRides()));
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
