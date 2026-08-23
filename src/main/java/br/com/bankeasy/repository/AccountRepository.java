package br.com.bankeasy.repository;

import br.com.bankeasy.model.Account;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class AccountRepository {
    private final Map<String, Account> accounts = new HashMap<>();

    public void save(Account account) {
        accounts.put(account.getHolder(), account);
    }

    public Optional<Account> findByHolder(String holder) {
        return Optional.ofNullable(accounts.get(holder));
    }
}
