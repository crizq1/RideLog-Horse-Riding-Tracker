package com.ridelog;

import java.util.ArrayList;
import java.util.List;

/** Maintains the application's horse and ride collections. */
public class RideTracker {
    private final ArrayList<Horse> horses = new ArrayList<>();
    private final ArrayList<Ride> rides = new ArrayList<>();

    public void addHorse(Horse horse) {
        horses.add(horse);
    }

    public void addRide(Ride ride) {
        rides.add(ride);
    }

    public ArrayList<Horse> getHorses() {
        return new ArrayList<>(horses);
    }

    public ArrayList<Ride> getRides() {
        return new ArrayList<>(rides);
    }

    /** Searches ride summaries and notes without changing the stored collection. */
    public List<Ride> searchRides(String term) {
        String query = term == null ? "" : term.toLowerCase().trim();
        ArrayList<Ride> matches = new ArrayList<>();
        for (Ride ride : rides) {
            String searchable = (ride.getSummary() + " " + ride.getNotes()).toLowerCase();
            if (searchable.contains(query)) {
                matches.add(ride);
            }
        }
        return matches;
    }
}
