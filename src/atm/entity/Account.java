package atm.entity;

import java.util.Objects;

public class Account {

    private final String id;
    private long balanceCents;
    private final String pinHash; // for demo store raw pin or hashed

    public Account(String id, long balanceCents, String pinHash) {
        this.id = id;
        this.balanceCents = balanceCents;
        this.pinHash = pinHash;
    }

    public String getId() {
        return id;
    }

    public long getBalanceCents() {
        return balanceCents;
    }

    public void debit(long cents) {
        this.balanceCents -= cents;
    }

    public void credit(long cents) {
        this.balanceCents += cents;
    }

    public boolean verifyPin(String pin) {
        return Objects.equals(pinHash, pin);
    }
}