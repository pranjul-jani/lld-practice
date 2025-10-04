package atm.repo;

import atm.entity.Account;

import java.util.Optional;

public interface BankDatabase {
    Optional<Account> getAccount(String accountId);

    void updateAccount(Account account);
}