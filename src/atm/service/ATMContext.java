package atm.service;

import atm.entity.Account;
import atm.entity.Card;
import atm.entity.Transaction;
import atm.repo.BankDatabase;
import atm.states.ATMState;
import atm.states.IdleState;


public class ATMContext {
    private ATMState state;
    private final BankDatabase bankDb;
    private final CashDispenser dispenser;
    // session fields
    private Card currentCard;
    private Account currentAccount;
    private Transaction selectedTransaction;
    private long requestedAmountCents;

    public ATMContext(BankDatabase bankDb, CashDispenser dispenser) {
        this.bankDb = bankDb;
        this.dispenser = dispenser;
        this.state = new IdleState(this);
    }

    /* state management */
    public void setState(ATMState s) {
        this.state = s;
    }

    public ATMState getState() {
        return state;
    }

    /* resources access */
    public BankDatabase getBankDb() {
        return bankDb;
    }

    public CashDispenser getDispenser() {
        return dispenser;
    }

    /* session getters/setters */
    public void setCurrentCard(Card c) {
        this.currentCard = c;
    }

    public Card getCurrentCard() {
        return currentCard;
    }

    public void setCurrentAccount(Account a) {
        this.currentAccount = a;
    }

    public Account getCurrentAccount() {
        return currentAccount;
    }

    public void setSelectedTransaction(Transaction t) {
        this.selectedTransaction = t;
    }

    public Transaction getSelectedTransaction() {
        return selectedTransaction;
    }

    public void setRequestedAmountCents(long a) {
        this.requestedAmountCents = a;
    }

    public long getRequestedAmountCents() {
        return requestedAmountCents;
    }

    /* delegate user actions to state */
    public void insertCard(Card card) {
        state.insertCard(card);
    }

    public void ejectCard() {
        state.ejectCard();
    }

    public void enterPin(String pin) {
        state.enterPin(pin);
    }

    public void selectTransaction(Transaction t) {
        state.selectTransaction(t);
    }

    public void enterAmount(long cents) {
        state.enterAmount(cents);
    }

    public void cancel() {
        state.cancel();
    }

    /* convenience: reset session */
    public void resetSession() {
        this.currentCard = null;
        this.currentAccount = null;
        this.selectedTransaction = null;
        this.requestedAmountCents = 0;
    }
}
