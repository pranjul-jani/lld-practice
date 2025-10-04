package atm.states;

import atm.entity.Account;
import atm.entity.Card;
import atm.entity.Transaction;
import atm.service.ATMContext;


public class DispenseState implements ATMState {
    private final ATMContext ctx;

    DispenseState(ATMContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void insertCard(Card card) {
        System.out.println("[Dispense] busy dispensing.");
    }

    @Override
    public void ejectCard() {
        System.out.println("[Dispense] cannot eject while dispensing.");
    }

    @Override
    public void enterPin(String pin) {
        System.out.println("[Dispense] busy...");
    }

    @Override
    public void selectTransaction(Transaction t) {
        System.out.println("[Dispense] busy...");
    }

    @Override
    public void enterAmount(long amountCents) {
        System.out.println("[Dispense] Dispensing " + amountCents);
        boolean ok = ctx.getDispenser().dispense(amountCents);
        if (!ok) {
            System.out.println("[Dispense] Dispense failed. ATM might be out of service.");
            ctx.setState(new OutOfServiceState(ctx));
            return;
        }
        // update account
        Account acct = ctx.getCurrentAccount();
        acct.debit(amountCents);
        ctx.getBankDb().updateAccount(acct);
        System.out.println("[Dispense] Please collect cash. New balance: " + acct.getBalanceCents());
        // finish session
        ctx.resetSession();
        ctx.setState(new IdleState(ctx));
    }

    @Override
    public void cancel() {
        System.out.println("[Dispense] cannot cancel during dispense.");
    }
}
