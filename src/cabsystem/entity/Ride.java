package cabsystem.entity;

import cabsystem.enums.RideStatus;

import java.util.UUID;

public class Ride {
    private final String id;
    private final String source;
    private final String destination;
    private final String riderId;
    private final String driverId;
    private RideStatus rideStatus;
    int driverRating;
    int riderRating;
    private final double fare;

    public Ride(String source, String destination, String riderId, String driverId, double fare) {
        this.id = UUID.randomUUID().toString();
        this.source = source;
        this.destination = destination;
        this.riderId = riderId;
        this.driverId = driverId;
        this.rideStatus = RideStatus.BOOKED;
        this.fare = fare;
    }

    public RideStatus getRideStatus() {
        return rideStatus;
    }

    public void setRideStatus(RideStatus rideStatus) {
        this.rideStatus = rideStatus;
    }

    public String getId() {
        return id;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public String getRiderId() {
        return riderId;
    }

    public String getDriverId() {
        return driverId;
    }

    public int getDriverRating() {
        return driverRating;
    }

    public void setDriverRating(int driverRating) {
        this.driverRating = driverRating;
    }

    public int getRiderRating() {
        return riderRating;
    }

    public void setRiderRating(int riderRating) {
        this.riderRating = riderRating;
    }

    public double getFare() {
        return fare;
    }

    @Override
    public String toString() {
        return "Ride{" +
                "id='" + id + '\'' +
                ", source='" + source + '\'' +
                ", destination='" + destination + '\'' +
                ", riderId='" + riderId + '\'' +
                ", driverId='" + driverId + '\'' +
                ", rideStatus=" + rideStatus +
                ", driverRating=" + driverRating +
                ", riderRating=" + riderRating +
                ", fare=" + fare +
                '}';
    }
}
