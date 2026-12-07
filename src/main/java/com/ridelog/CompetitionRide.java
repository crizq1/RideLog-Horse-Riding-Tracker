package com.ridelog;

import java.time.LocalDate;

/** A competition or show ride with event and placing information. */
public class CompetitionRide extends Ride {
    private String eventName;
    private int placing;

    public CompetitionRide(LocalDate date, int duration, String discipline,
                            int rating, String notes, Horse horse,
                            String eventName, int placing) {
        super(date, duration, discipline, rating, notes, horse);
        this.eventName = eventName;
        this.placing = placing;
    }

    public String getEventName() { return eventName; }
    public int getPlacing() { return placing; }

    @Override
    public String getSummary() {
        return super.getSummary() + " | Event: " + eventName + " | Placing: " + placing;
    }
}
