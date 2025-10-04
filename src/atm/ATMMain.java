package atm;

import atm.entity.Account;
import atm.entity.Card;
import atm.entity.Transaction;
import atm.repo.InMemoryBankDatabase;
import atm.service.ATMContext;
import atm.service.CashDispenser;
import atm.service.SimpleCashDispenser;

public class ATMMain {
    public static void main(String[] args) {
        // setup bank DB and ATM
        InMemoryBankDatabase bank = new InMemoryBankDatabase();
        // create account with ₹1000.00 -> 100000 cents
        Account a1 = new Account("acct-1", 100000, "1234");
        bank.addAccount(a1);
        CashDispenser dispenser = new SimpleCashDispenser(50000); // ₹500.00 available

        ATMContext atm = new ATMContext(bank, dispenser);

        // simulate user
        Card card = new Card("card-1", "acct-1");

        atm.insertCard(card);            // Idle -> CardInserted
        atm.enterPin("1234");            // CardInserted -> Authenticated
        atm.selectTransaction(Transaction.WITHDRAW);
        atm.enterAmount(20000);          // ₹200.00 -> Dispense and finish

        // try withdraw more than atm cash
        atm.insertCard(card);
        atm.enterPin("1234");
        atm.selectTransaction(Transaction.WITHDRAW);
        atm.enterAmount(40000); // ATM has 30000 left -> insufficient ATM cash

        // incorrect PIN scenario
        atm.insertCard(card);
        atm.enterPin("0000");
        atm.enterPin("0000");
        atm.enterPin("0000"); // after 3 incorrect attempts card auto ejected/blocked

        // balance check
        atm.insertCard(card);
        atm.enterPin("1234");
        atm.selectTransaction(Transaction.BALANCE);

        System.out.println("ATM cash left: " + dispenser.totalCashCents());
    }
}