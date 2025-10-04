package cabsystem.service.impl;

import cabsystem.dto.RideRequest;
import cabsystem.entity.Driver;
import cabsystem.entity.Rider;
import cabsystem.service.RideBookingStrategy;

import java.util.Collection;
import java.util.Optional;

public class HighestRidesStrategy implements RideBookingStrategy {

    private final DriverService driverService;

    public HighestRidesStrategy(DriverService driverService) {
        this.driverService = driverService;
    }

    @Override
    public Optional<Driver> findDriver(RideRequest rideRequest) {
        Collection<Driver> driverList = driverService.getAllDrivers();

        if (driverList == null || driverList.isEmpty()) {
            return Optional.of(null);
        }

        int maxRides = Integer.MIN_VALUE;
        Driver currentDriver = null;

        for (Driver driver : driverList) {
            if (driver.isAvailable() && driver.getVehicle().getVehicleType().equals(rideRequest.getVehicleType()) && driver.getHistoricRides().size() > maxRides) {
                maxRides = driver.getHistoricRides().size();
                currentDriver = driver;
            }
        }

        return currentDriver == null ? Optional.empty() : Optional.of(currentDriver);

    }
}
