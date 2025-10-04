package atm.states;

import atm.entity.Account;
import atm.entity.Card;
import atm.entity.Transaction;
import atm.service.ATMContext;

public class TransactionState implements ATMState {
    private final ATMContext ctx;

    public TransactionState(ATMContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void insertCard(Card card) {
        System.out.println("[Tx] operation in progress.");
    }

    @Override
    public void ejectCard() {
        System.out.println("[Tx] Cannot eject during transaction.");
    }

    @Override
    public void enterPin(String pin) {
        System.out.println("[Tx] Already authenticated.");
    }

    @Override
    public void selectTransaction(Transaction t) {
        System.out.println("[Tx] Transaction already selected.");
    }

    @Override
    public void enterAmount(long amountCents) {
        System.out.println("[Tx] Amount entered: " + amountCents);
        ctx.setRequestedAmountCents(amountCents);
        if (ctx.getSelectedTransaction() == Transaction.WITHDRAW) {
            Account acct = ctx.getCurrentAccount();
            if (acct.getBalanceCents() < amountCents) {
                System.out.println("[Tx] Insufficient account balance.");
                ctx.setState(new AuthenticatedState(ctx)); // go back to menu
                return;
            }
            if (!ctx.getDispenser().hasSufficientCash(amountCents)) {
                System.out.println("[Tx] ATM has insufficient cash.");
                ctx.setState(new AuthenticatedState(ctx));
                return;
            }
            ctx.setState(new DispenseState(ctx));
            ctx.getState().enterAmount(amountCents); // delegate to dispense state to proceed
        } else if (ctx.getSelectedTransaction() == Transaction.DEPOSIT) {
            // deposit flow (simplified)
            Account acct = ctx.getCurrentAccount();
            acct.credit(amountCents);
            ctx.getBankDb().updateAccount(acct);
            System.out.println("[Tx] Deposited. New balance: " + acct.getBalanceCents());
            ctx.setState(new AuthenticatedState(ctx));
        } else {
            System.out.println("[Tx] Unsupported transaction.");
            ctx.setState(new AuthenticatedState(ctx));
        }
    }

    @Override
    public void cancel() {
        System.out.println("[Tx] Transaction cancelled.");
        ctx.setState(new AuthenticatedState(ctx));
    }
}
