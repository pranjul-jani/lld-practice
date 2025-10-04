package airportbenefits.entity;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Terminal {
    private final String id;
    private final String name;
    private final String airportCode;
    Map<String, Outlet> outletMap;
    Set<OutletType> acceptedOutletType;

    public Terminal(String id, String name, String airportCode, Set<OutletType> acceptedOutletType) {
        this.id = id;
        this.name = name;
        this.airportCode = airportCode;
        this.acceptedOutletType = acceptedOutletType;
        this.outletMap = new ConcurrentHashMap<>();
    }

    public void addOutlet(Outlet outlet) {
        outletMap.put(outlet.getId(), outlet);
    }

    public String getId() {
        return id;
    }

    public String getAirportCode() {
        return airportCode;
    }

    public Map<String, Outlet> getOutletMap() {
        return outletMap;
    }

    public void setOutletMap(Map<String, Outlet> outletMap) {
        this.outletMap = outletMap;
    }

    public Set<OutletType> getAcceptedOutletType() {
        return acceptedOutletType;
    }

    public void setAcceptedOutletType(Set<OutletType> acceptedOutletType) {
        this.acceptedOutletType = acceptedOutletType;
    }

    public String getName() {
        return name;
    }
}

