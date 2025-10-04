package cabsystem.entity;

import cabsystem.enums.Gender;
import cabsystem.enums.RideStatus;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

public class Rider extends RideObserver {
    private final String id;
    private final String name;
    int rating;
    private Ride currentRide;
    private final Gender gender;
    List<Ride> historicRides;

    public Rider(String name, int rating, Gender gender) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.rating = rating;
        this.gender = gender;
        this.historicRides = new CopyOnWriteArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public Ride getCurrentRide() {
        return currentRide;
    }

    public void setCurrentRide(Ride currentRide) {
        this.currentRide = currentRide;
    }

    public Gender getGender() {
        return gender;
    }

    public List<Ride> getHistoricRides() {
        return historicRides;
    }

    public void addToHistoricRides(Ride ride) {
        this.historicRides.add(ride);
    }

    @Override
    public void observe(String rideId, RideStatus oldStatus, RideStatus newStatus) {
        System.out.print("Rider rideId has changed status from oldStatus " + oldStatus + " to " + newStatus);
    }

}
