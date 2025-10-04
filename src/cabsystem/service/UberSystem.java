package cabsystem.service;

import cabsystem.dto.RideRequest;
import cabsystem.entity.Driver;
import cabsystem.entity.Ride;
import cabsystem.entity.Rider;
import cabsystem.entity.Vehicle;
import cabsystem.enums.Gender;
import cabsystem.service.impl.DriverService;
import cabsystem.service.impl.RiderService;

import java.util.Map;
import java.util.Optional;

public interface UberSystem {

    Driver onboardDriver(String name, Gender gender, Vehicle vehicle, int rating);
    Rider onboardRider(String name, Gender gender, int rating);
    Optional<Ride> bookRide(RideRequest rideRequest, RideBookingStrategy rideBookingStrategy);
    boolean cancelRide(String rideId);
    boolean completeRide(String rideId);

}
