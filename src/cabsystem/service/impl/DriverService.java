package cabsystem.service.impl;

import cabsystem.entity.Driver;
import cabsystem.entity.Ride;
import cabsystem.entity.Vehicle;
import cabsystem.enums.Gender;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class DriverService {
    Map<String, Driver> driverMap;

    public DriverService() {
        this.driverMap = new ConcurrentHashMap<>();
    }

    public Driver onboardDriver(String name, Gender gender, Vehicle vehicle, int rating) {
        Driver driver = new Driver(name, gender, rating, vehicle);
        driverMap.put(driver.getId(), driver);
        return driver;
    }

    public Optional<Driver> getDriverById(String id) {
        Driver driver = driverMap.get(id);
        return driver == null ? Optional.empty() : Optional.of(driver);
    }

    public Collection<Driver> getAllDrivers() {
        return driverMap.values();
    }
}
