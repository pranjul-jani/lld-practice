package cabsystem.entity;

import cabsystem.enums.Gender;
import cabsystem.enums.RideStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

public class Driver extends RideObserver {
    private final String id;
    private final String name;
    private final Gender gender;
    private Ride currentRide;
    Vehicle vehicle;
    int rating;
    private final List<Ride> historicRides;

    public Driver(String name, Gender gender, int rating, Vehicle vehicle) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.gender = gender;
        this.vehicle = vehicle;
        this.rating = rating;
        this.historicRides = new CopyOnWriteArrayList<>();
    }

    public boolean isAvailable() {
        return currentRide == null;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Gender getGender() {
        return gender;
    }

    public Ride getCurrentRide() {
        return currentRide;
    }

    public void setCurrentRide(Ride currentRide) {
        this.currentRide = currentRide;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public void addToHistoricRides(Ride ride) {
        this.historicRides.add(ride);
    }

    public List<Ride> getHistoricRides() {
        return new ArrayList<>(historicRides);
    }

    @Override
    public void observe(String rideId, RideStatus oldStatus, RideStatus newStatus) {
        System.out.print("Driver rideId has changed status from oldStatus " + oldStatus + " to " + newStatus);
    }
}
