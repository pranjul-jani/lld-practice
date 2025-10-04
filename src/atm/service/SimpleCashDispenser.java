package atm.service;

public class SimpleCashDispenser implements CashDispenser {
    private long cashCents;

    public SimpleCashDispenser(long initialCents) {
        this.cashCents = initialCents;
    }

    @Override
    public boolean hasSufficientCash(long cents) {
        return cashCents >= cents;
    }

    @Override
    public boolean dispense(long cents) {
        if (cashCents >= cents) {
            cashCents -= cents;
            return true;
        }
        return false;
    }

    @Override
    public long totalCashCents() {
        return cashCents;
    }
}
