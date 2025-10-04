package atm.repo;

import atm.entity.Account;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryBankDatabase implements BankDatabase {
    private final Map<String, Account> accounts = new ConcurrentHashMap<>();

    public void addAccount(Account a) {
        accounts.put(a.getId(), a);
    }

    @Override
    public Optional<Account> getAccount(String accountId) {
        return Optional.ofNullable(accounts.get(accountId));
    }

    @Override
    public void updateAccount(Account account) {
        accounts.put(account.getId(), account);
    }
}