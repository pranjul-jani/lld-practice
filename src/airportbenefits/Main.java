package airportbenefits;

import airportbenefits.entity.*;
import airportbenefits.service.AirportSystem;

import java.time.Duration;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        AirportSystem airportSystem = new AirportSystem();
        Outlet outlet = new Outlet("O1", "DEL", "T1", OutletType.GAMING);


        long t = System.currentTimeMillis();;
        long millisAfter2Hours = t + Duration.ofHours(2).toMillis();

        BoardingPass boardingPass = new BoardingPass("b1", "u1", millisAfter2Hours, "DEL", "BAN");
        User user = new User("u1", "A", boardingPass);

        Terminal terminal1 = new Terminal("T1", "T1", "DEL", java.util.Set.of(OutletType.GAMING));
        terminal1.addOutlet(outlet);
        Airport airport = airportSystem.onboardAirport("DEL", "Delhi", 80, 1000, Set.of(terminal1));

        airportSystem.getAirportStats("DEL");
        System.out.println("**************");
        System.out.println(airportSystem.addTransactionForReimbursement(airport, terminal1, outlet, user, 2000, System.currentTimeMillis()));
        System.out.println("**************");
        airportSystem.stats();


    }
}
