package cabsystem.service;

import cabsystem.dto.RideRequest;
import cabsystem.entity.Driver;
import cabsystem.entity.Rider;

import java.util.Optional;

public interface RideBookingStrategy {
    Optional<Driver> findDriver(RideRequest rideRequest);
}
