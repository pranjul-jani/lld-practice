package atm.states;

import atm.entity.Card;
import atm.entity.Transaction;
import atm.service.ATMContext;

public class OutOfServiceState implements ATMState {
    private final ATMContext ctx;

    OutOfServiceState(ATMContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void insertCard(Card card) {
        System.out.println("[OOS] ATM out of service.");
    }

    @Override
    public void ejectCard() {
        System.out.println("[OOS] ATM out of service.");
    }

    @Override
    public void enterPin(String pin) {
        System.out.println("[OOS] ATM out of service.");
    }

    @Override
    public void selectTransaction(Transaction t) {
        System.out.println("[OOS] ATM out of service.");
    }

    @Override
    public void enterAmount(long amountCents) {
        System.out.println("[OOS] ATM out of service.");
    }

    @Override
    public void cancel() {
        System.out.println("[OOS] ATM out of service.");
    }
}
