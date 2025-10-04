package atm.states;

import atm.entity.Account;
import atm.entity.Card;
import atm.entity.Transaction;
import atm.service.ATMContext;

import java.util.Optional;

public class IdleState implements ATMState {
    private final ATMContext ctx;

    public IdleState(ATMContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void insertCard(Card card) {
        System.out.println("[Idle] Card inserted: " + card.getCardId());
        ctx.setCurrentCard(card);
        // load account (if exists)
        Optional<Account> acct = ctx.getBankDb().getAccount(card.getAccountId());
        if (!acct.isPresent()) {
            System.out.println("[Idle] Unknown account for card. Ejecting.");
            ctx.resetSession();
            return;
        }
        ctx.setCurrentAccount(acct.get());
        ctx.setState(new CardInsertedState(ctx));
    }

    @Override
    public void ejectCard() {
        System.out.println("[Idle] No card to eject.");
    }

    @Override
    public void enterPin(String pin) {
        System.out.println("[Idle] Insert card first.");
    }

    @Override
    public void selectTransaction(Transaction t) {
        System.out.println("[Idle] Insert card first.");
    }

    @Override
    public void enterAmount(long amountCents) {
        System.out.println("[Idle] Insert card first.");
    }

    @Override
    public void cancel() {
        System.out.println("[Idle] Nothing to cancel.");
    }
}