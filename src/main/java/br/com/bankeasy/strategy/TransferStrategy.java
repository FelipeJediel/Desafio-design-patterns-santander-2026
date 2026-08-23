package br.com.bankeasy.strategy;

import br.com.bankeasy.model.Account;

import java.math.BigDecimal;

public interface TransferStrategy {
    void transfer(Account source, Account destination, BigDecimal amount);

    String getName();
}
