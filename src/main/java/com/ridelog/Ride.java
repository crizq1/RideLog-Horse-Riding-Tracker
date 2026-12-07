package com.ridelog;

import java.time.LocalDate;

/** Represents a general riding session. Specialized rides inherit from this class. */
public class Ride {
    private LocalDate date;
    private int duration;
    private String discipline;
    private int rating;
    private String notes;
    private Horse horse;

    public Ride(LocalDate date, int duration, String discipline,
                int rating, String notes, Horse horse) {
        this.date = date;
        this.duration = duration;
        this.discipline = discipline;
        this.rating = rating;
        this.notes = notes;
        this.horse = horse;
    }

    public LocalDate getDate() { return date; }
    public int getDuration() { return duration; }
    public String getDiscipline() { return discipline; }
    public int getRating() { return rating; }
    public String getNotes() { return notes; }
    public Horse getHorse() { return horse; }

    /** Returns a readable summary; subclasses customize it through overriding. */
    public String getSummary() {
        return date + " | " + horse.getName() + " | " + discipline
                + " | " + duration + " min | Rating: " + rating + "/5";
    }

    @Override
    public String toString() {
        return getSummary() + (notes == null || notes.isBlank() ? "" : " | " + notes);
    }
}
