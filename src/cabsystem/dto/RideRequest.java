package cabsystem.dto;

import cabsystem.entity.Vehicle;
import cabsystem.enums.VehicleType;

public class RideRequest {
    private final String riderId;
    private final String source;
    private final String destination;
    private final VehicleType vehicleType;
    private final double fare;

    public RideRequest(String riderId, String source, String destination, VehicleType vehicleType, double fare) {
        this.riderId = riderId;
        this.source = source;
        this.destination = destination;
        this.vehicleType = vehicleType;
        this.fare = fare;
    }

    public String getRiderId() {
        return riderId;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public double getFare() {
        return fare;
    }
}
