package atm.states;

import atm.entity.Card;
import atm.entity.Transaction;
import atm.service.ATMContext;

public class AuthenticatedState implements ATMState {
    private final ATMContext ctx;

    public AuthenticatedState(ATMContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void insertCard(Card card) {
        System.out.println("[Auth] Card already present.");
    }

    @Override
    public void ejectCard() {
        System.out.println("[Auth] Ejecting card.");
        ctx.resetSession();
        ctx.setState(new IdleState(ctx));
    }

    @Override
    public void enterPin(String pin) {
        System.out.println("[Auth] Already authenticated.");
    }

    @Override
    public void selectTransaction(Transaction t) {
        System.out.println("[Auth] Transaction selected: " + t);
        ctx.setSelectedTransaction(t);
        if (t == Transaction.BALANCE) {
            System.out.println("[Auth] Balance: " + centsToDisplay(ctx.getCurrentAccount().getBalanceCents()));
            // stay in AuthenticatedState or eject
        } else if (t == Transaction.DEPOSIT) {
            ctx.setState(new TransactionState(ctx));
        } else if (t == Transaction.WITHDRAW) {
            ctx.setState(new TransactionState(ctx));
        } else if (t == Transaction.CANCEL) {
            ejectCard();
        }
    }

    @Override
    public void enterAmount(long amountCents) {
        System.out.println("[Auth] Select transaction first.");
    }

    @Override
    public void cancel() {
        ejectCard();
    }

    private String centsToDisplay(long cents) {
        return String.format("₹%d.%02d", cents / 100, cents % 100);
    }
}
