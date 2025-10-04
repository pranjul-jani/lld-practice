package atm.states;

import atm.entity.Account;
import atm.entity.Card;
import atm.entity.Transaction;
import atm.service.ATMContext;


public class CardInsertedState implements ATMState {
    private final ATMContext ctx;
    private int pinAttempts = 0;

    public CardInsertedState(ATMContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void insertCard(Card card) {
        System.out.println("[CardInserted] Card already present.");
    }

    @Override
    public void ejectCard() {
        System.out.println("[CardInserted] Ejecting card.");
        ctx.resetSession();
        ctx.setState(new IdleState(ctx));
    }

    @Override
    public void enterPin(String pin) {
        System.out.println("[CardInserted] PIN entered.");
        Account a = ctx.getCurrentAccount();
        if (a == null) {
            System.out.println("[CardInserted] No account loaded.");
            ctx.ejectCard();
            return;
        }
        if (a.verifyPin(pin)) {
            System.out.println("[CardInserted] PIN correct. Authenticated.");
            ctx.setState(new AuthenticatedState(ctx));
        } else {
            pinAttempts++;
            System.out.println("[CardInserted] Incorrect PIN. Attempts: " + pinAttempts);
            if (pinAttempts >= 3) {
                System.out.println("[CardInserted] Card blocked after 3 attempts. Ejecting.");
                ctx.resetSession();
                ctx.setState(new IdleState(ctx));
            }
        }
    }

    @Override
    public void selectTransaction(Transaction t) {
        System.out.println("[CardInserted] Enter PIN first.");
    }

    @Override
    public void enterAmount(long amountCents) {
        System.out.println("[CardInserted] Enter PIN first.");
    }

    @Override
    public void cancel() {
        ejectCard();
    }
}

