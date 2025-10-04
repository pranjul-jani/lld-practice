package cabsystem.entity;

import cabsystem.enums.RideStatus;

public abstract class RideObserver {
    abstract void observe(String rideId, RideStatus oldStatus, RideStatus newStatus);
}
