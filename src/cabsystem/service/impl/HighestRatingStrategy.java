package cabsystem.service.impl;

import cabsystem.dto.RideRequest;
import cabsystem.entity.Driver;
import cabsystem.service.RideBookingStrategy;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;

public class HighestRatingStrategy implements RideBookingStrategy {

    DriverService driverService;

    public HighestRatingStrategy(DriverService driverService) {
        this.driverService = driverService;
    }

    @Override
    public Optional<Driver> findDriver(RideRequest rideRequest) {
        Collection<Driver> driverList = driverService.getAllDrivers();

        if (driverList == null || driverList.isEmpty()) {
            return Optional.empty();
        }

        int highestRating = Integer.MIN_VALUE;
        Driver currentDriver = null;

        for (Driver driver : driverList) {
            if (driver.isAvailable() && driver.getVehicle().getVehicleType().equals(rideRequest.getVehicleType()) && driver.getRating() > highestRating) {
                highestRating = driver.getRating();
                currentDriver = driver;
            }
        }

        return currentDriver == null ? Optional.empty() : Optional.of(currentDriver);

    }
}
