package com.ridelog;

import java.time.LocalDate;

/** A regular ride with an additional training focus. */
public class TrainingRide extends Ride {
    private String trainingFocus;

    public TrainingRide(LocalDate date, int duration, String discipline,
                        int rating, String notes, Horse horse, String trainingFocus) {
        super(date, duration, discipline, rating, notes, horse);
        this.trainingFocus = trainingFocus;
    }

    public String getTrainingFocus() { return trainingFocus; }

    @Override
    public String getSummary() {
        return super.getSummary() + " | Training focus: " + trainingFocus;
    }
}
