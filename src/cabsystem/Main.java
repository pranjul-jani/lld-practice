package cabsystem;

import cabsystem.dto.RideRequest;
import cabsystem.entity.Driver;
import cabsystem.entity.Ride;
import cabsystem.entity.Rider;
import cabsystem.entity.Vehicle;
import cabsystem.enums.Gender;
import cabsystem.enums.VehicleType;
import cabsystem.service.RideBookingStrategy;
import cabsystem.service.UberSystem;
import cabsystem.service.impl.*;

import java.util.Optional;

public class Main {

    public static void main(String[] args) {
        DriverService driverService = new DriverService();
        RiderService riderService = new RiderService();

        RideBookingStrategy highestRidesStrategy = new HighestRidesStrategy(driverService);
        RideBookingStrategy higestRatingStrategy = new HighestRatingStrategy(driverService);


        UberSystem uberSystem = new UberSystemImpl(driverService, riderService);

        Driver driverA = uberSystem.onboardDriver("DriverA", Gender.MALE, new Vehicle("1673", "Red", VehicleType.GO), 4);
        Driver driverB = uberSystem.onboardDriver("DriverB", Gender.MALE, new Vehicle("1656", "White", VehicleType.GO), 3);

        Driver driverC = uberSystem.onboardDriver("DriverC", Gender.MALE, new Vehicle("1657", "White", VehicleType.SEDAN), 4);
        Driver driverD = uberSystem.onboardDriver("DriverD", Gender.MALE, new Vehicle("1658", "White", VehicleType.SEDAN), 3);


        Driver driverE = uberSystem.onboardDriver("DriverE", Gender.MALE, new Vehicle("1651", "White", VehicleType.SUV), 5);
        Driver driverF = uberSystem.onboardDriver("DriverF", Gender.MALE, new Vehicle("1652", "White", VehicleType.SUV), 3);


        Rider riderA = uberSystem.onboardRider("UserA", Gender.MALE, 5);
        Rider riderB = uberSystem.onboardRider("UserB", Gender.MALE, 5);
        Rider riderC = uberSystem.onboardRider("UserC", Gender.FEMALE, 3);

        RideRequest rideRequest1 = new RideRequest(riderA.getId(), "whitefield", "hsr", VehicleType.GO, 10.00);

        Optional<Ride> ride1 = uberSystem.bookRide(rideRequest1, higestRatingStrategy);

        System.out.print(ride1.get());

        boolean completed = uberSystem.completeRide(ride1.get().getId());

        RideRequest rideRequest2 = new RideRequest(riderB.getId(), "whitefield", "hsr", VehicleType.GO, 10.00);

        Optional<Ride> ride2 = uberSystem.bookRide(rideRequest2, highestRidesStrategy);

        System.out.print(ride2.get());









    }




}
