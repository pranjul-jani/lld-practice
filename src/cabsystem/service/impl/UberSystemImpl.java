package cabsystem.service.impl;

import cabsystem.DriverNotFoundException;
import cabsystem.RideNotFoundException;
import cabsystem.dto.RideRequest;
import cabsystem.entity.Driver;
import cabsystem.entity.Ride;
import cabsystem.entity.Rider;
import cabsystem.entity.Vehicle;
import cabsystem.enums.Gender;
import cabsystem.enums.RideStatus;
import cabsystem.service.RideBookingStrategy;
import cabsystem.service.UberSystem;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class UberSystemImpl implements UberSystem {
    private final DriverService driverService;
    private final RiderService riderService;
    private final Map<String, Ride> rideMap;

    public UberSystemImpl(DriverService driverService, RiderService riderService) {
        this.driverService = driverService;
        this.riderService = riderService;
        this.rideMap = new ConcurrentHashMap<>();
    }

    @Override
    public Driver onboardDriver(String name, Gender gender, Vehicle vehicle, int rating) {
        return driverService.onboardDriver(name, gender, vehicle, rating);
    }

    @Override
    public Rider onboardRider(String name, Gender gender, int rating) {
        return riderService.onboardRider(name, gender, rating);
    }

    @Override
    public Optional<Ride> bookRide(RideRequest rideRequest, RideBookingStrategy rideBookingStrategy) {

        Optional<Rider> riderOptional = riderService.getRiderById(rideRequest.getRiderId());
        if (!riderOptional.isPresent()) {
            throw new IllegalArgumentException("Ride should be requested by verified rider " + rideRequest.getRiderId());
        }

        Optional<Driver> driverOptional = rideBookingStrategy.findDriver(rideRequest);

        if (!driverOptional.isPresent()) {
            throw new DriverNotFoundException("No driver found for source " + rideRequest.getSource() + " destination " + rideRequest.getDestination());
        }

        Ride ride = new Ride(rideRequest.getSource(), rideRequest.getDestination(), rideRequest.getRiderId(), driverOptional.get().getId(),  rideRequest.getFare());
        driverOptional.get().setCurrentRide(ride);
        riderOptional.get().setCurrentRide(ride);

        rideMap.put(ride.getId(), ride);

        return Optional.of(ride);

    }

    @Override
    public boolean cancelRide(String rideId) {

        Ride ride = rideMap.get(rideId);

        if (ride == null) {
            throw new RideNotFoundException("Ride id is not valid " + rideId);
        }

        RideStatus status = ride.getRideStatus();

        if (status == RideStatus.CANCELLED || status == RideStatus.COMPLETED) {
            System.out.println("Invalid Ride Status cannot be cancelled");
            return false;
        }

        Optional<Rider> riderOptional = riderService.getRiderById(ride.getRiderId());
        Optional<Driver> driverOptional = driverService.getDriverById(ride.getDriverId());

        riderOptional.get().setCurrentRide(null);
        driverOptional.get().setCurrentRide(null);

        riderOptional.get().observe(ride.getId(), ride.getRideStatus(), RideStatus.CANCELLED);
        driverOptional.get().observe(ride.getId(), ride.getRideStatus(), RideStatus.CANCELLED);

        ride.setRideStatus(RideStatus.CANCELLED);

        System.out.println("Ride with rideId " + rideId + " is cacelled");
        return true;


    }

    @Override
    public boolean completeRide(String rideId) {
        Ride ride = rideMap.get(rideId);

        if (ride == null) {
            throw new RideNotFoundException("Ride id is not valid " + rideId);
        }

        RideStatus status = ride.getRideStatus();

        if (status == RideStatus.CANCELLED || status == RideStatus.COMPLETED) {
            System.out.println("Invalid Ride Status cannot be completed");
            return false;
        }

        Optional<Rider> riderOptional = riderService.getRiderById(ride.getRiderId());
        Optional<Driver> driverOptional = driverService.getDriverById(ride.getDriverId());

        riderOptional.get().setCurrentRide(null);
        driverOptional.get().setCurrentRide(null);

        riderOptional.get().observe(ride.getId(), ride.getRideStatus(), RideStatus.COMPLETED);
        driverOptional.get().observe(ride.getId(), ride.getRideStatus(), RideStatus.COMPLETED);

        riderOptional.get().addToHistoricRides(ride);
        driverOptional.get().addToHistoricRides(ride);

        ride.setRideStatus(RideStatus.COMPLETED);

        System.out.println("Ride with rideId " + rideId + " is completed");
        return true;
    }
}
