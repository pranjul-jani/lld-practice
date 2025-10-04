package airportbenefits.service;

import airportbenefits.entity.Transaction;
import airportbenefits.entity.*;
import airportbenefits.exceptions.InvalidAirportException;
import airportbenefits.exceptions.InvalidBoardingPassException;
import airportbenefits.exceptions.OutletNotFoundException;
import airportbenefits.exceptions.TimeWindowViolationException;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class AirportSystem {
    private final Map<String, Airport> airportMap;
    private final Map<String, Transaction> transactionMap;
    private final Map<String, Reimbursement> reimbursementMap;

    public AirportSystem() {
        this.airportMap = new ConcurrentHashMap<>();
        this.transactionMap = new ConcurrentHashMap<>();
        this.reimbursementMap = new ConcurrentHashMap<>();
    }

    public Airport onboardAirport(String code, String city, int rewardPercentage, double maxAmount, Set<Terminal> terminalSet) {

        if(airportMap.containsKey(code)) {
            throw new InvalidAirportException("This airport already exist");
        }

        Airport airport = new Airport(code, city, rewardPercentage, maxAmount, terminalSet);
        airportMap.put(code, airport);
        return airport;
    }

    public void getAirportStats(String code) {
        if(!airportMap.containsKey(code)) {
            throw new InvalidAirportException("This airport does not exist");
        }

        Airport airport = airportMap.get(code);

        System.out.println("Airport code :" + code + " city: " + airport.getCity());
        System.out.println("Airport Reimbursement % " + airport.getRewardPercentage() + " maxAmount " + airport.getMaxAmount());

        int terminalCount = 0;
        int outletCount = 0;


        for (Terminal terminal : airport.getTerminalSet()) {
            terminalCount += 1;
            System.out.println(code +  " terminal " + terminal.getName() + " has outlets");
            for (Outlet outlet : terminal.getOutletMap().values()) {
                outletCount += 1;
                System.out.println(outlet.toString());
            }
        }

        System.out.println("Airport code :" + code + " has terminals " + terminalCount + " outlets " + outletCount);

    }

    public Reimbursement addTransactionForReimbursement(Airport airport, Terminal terminal, Outlet outlet, User user, int amount, long transactionTime) {
        BoardingPass currentBoardingPass = user.getCurrentBoardingPassId();

        if (!Objects.equals(currentBoardingPass.getAirportFromCode(), outlet.getAirportCode())) {
            throw new InvalidAirportException("Boarding pass airport does not match outlet airport");
        }

        if (!terminal.getAcceptedOutletType().contains(outlet.getOutletType())) {
            throw new IllegalArgumentException("Outlet not supported");
        }

        if (!Objects.equals(terminal.getId(), outlet.getTerminalId())) {
            throw new OutletNotFoundException("Boarding pass airport does not match outlet airport");
        }

        if (transactionTime >= user.getCurrentBoardingPassId().getDepartureTime()) {
            throw new InvalidBoardingPassException("Boarding pass airport does not match outlet airport");
        }

        List<Transaction> transactionList = user.getTransactionList();
        if (!transactionList.isEmpty()) {
            Transaction previousTransaction = transactionList.get(0);
            long ptc = previousTransaction.getCreatedAt();
            final long TWO_HOURS_MS = 2L * 60L * 60L * 1000L; // 7_200_000
            boolean exactlyTwoHours = Math.abs(ptc - transactionTime) >= TWO_HOURS_MS;
            if (!exactlyTwoHours) {
                throw new TimeWindowViolationException("Too many trasactions");
            }
        }

        int reimburseAmount = 1;
        int percentAmount = 1;

        percentAmount = (amount * airport.getRewardPercentage())/100;
        if (percentAmount > airport.getMaxAmount()) {
            reimburseAmount = (int) airport.getMaxAmount();
        } else {
            reimburseAmount = percentAmount;
        }



        String currentId = UUID.randomUUID().toString();

        Transaction transaction = new Transaction(currentId, currentBoardingPass, user.getId(), outlet.getId(), transactionTime);
        Reimbursement reimbursement = new Reimbursement(currentId, user.getId(), reimburseAmount);

        transactionMap.put(currentId, transaction);
        reimbursementMap.put(currentId, reimbursement);

        user.addTransactionToUser(transaction);

        return reimbursement;

    }

    public void stats() {
        System.out.println("Total transaction with Reimbursements ");

        for (Map.Entry<String, Transaction> entry : transactionMap.entrySet()) {
            System.out.println("Transaction ");
            System.out.println(transactionMap.get(entry.getKey()));
            System.out.println("Reimbursement ");
            System.out.println(reimbursementMap.get(entry.getKey()));
        }
    }

}
