package atm.states;

import atm.entity.Card;
import atm.entity.Transaction;


public interface ATMState {
    void insertCard(Card card);

    void ejectCard();

    void enterPin(String pin);

    void selectTransaction(Transaction t);

    void enterAmount(long amountCents);

    void cancel();
}
