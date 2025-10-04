package airportbenefits.entity;

import java.util.ArrayList;
import java.util.List;

public class User {
    private final String id;
    private final String name;
    private final BoardingPass currentBoardingPassId;
    private final List<Transaction> transactionList;

    public User(String id, String name, BoardingPass currentBoardingPassId) {
        this.id = id;
        this.name = name;
        this.currentBoardingPassId = currentBoardingPassId;
        this.transactionList = new ArrayList<>();
    }

    public void addTransactionToUser(Transaction transaction) {
        this.transactionList.add(transaction);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BoardingPass getCurrentBoardingPassId() {
        return currentBoardingPassId;
    }

    public List<Transaction> getTransactionList() {
        return transactionList;
    }
}