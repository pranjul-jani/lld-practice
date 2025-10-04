package atm.service;

public interface CashDispenser {
    boolean hasSufficientCash(long cents);

    boolean dispense(long cents); // returns false if cannot dispense

    long totalCashCents();
}
