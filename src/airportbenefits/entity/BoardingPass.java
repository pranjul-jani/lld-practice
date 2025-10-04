package airportbenefits.entity;

public class BoardingPass {
    private final String id;
    private final String userId;
    private final long departureTime;
    private final String airportFromCode;
    private final String airportToCode;

    public BoardingPass(String id, String userId, long departureTime, String airportFromCode, String airportToCode) {
        this.id = id;
        this.userId = userId;
        this.departureTime = departureTime;
        this.airportFromCode = airportFromCode;
        this.airportToCode = airportToCode;
    }

    public long getDepartureTime() {
        return departureTime;
    }

    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getAirportFromCode() {
        return airportFromCode;
    }

    public String getAirportToCode() {
        return airportToCode;
    }
}