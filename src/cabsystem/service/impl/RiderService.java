package cabsystem.service.impl;

import cabsystem.entity.Driver;
import cabsystem.entity.Rider;
import cabsystem.entity.Vehicle;
import cabsystem.enums.Gender;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class RiderService {

    Map<String, Rider> riderMap;

    public RiderService() {
        this.riderMap = new ConcurrentHashMap<>();
    }

    public Rider onboardRider(String name, Gender gender, int rating) {
        Rider rider = new Rider(name, rating, gender);
        riderMap.put(rider.getId(), rider);
        return rider;
    }

    public Optional<Rider> getRiderById(String id) {
        Rider rider = riderMap.get(id);
        return rider == null ? Optional.empty() : Optional.of(rider);
    }

    public Collection<Rider> getAllRiders() {
        return riderMap.values();
    }

}
