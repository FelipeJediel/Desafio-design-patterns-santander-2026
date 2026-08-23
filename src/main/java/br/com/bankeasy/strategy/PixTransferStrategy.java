package br.com.bankeasy.strategy;

import br.com.bankeasy.model.Account;

import java.math.BigDecimal;

public class PixTransferStrategy implements TransferStrategy {
    @Override
    public void transfer(Account source, Account destination, BigDecimal amount) {
        source.withdraw(amount);
        destination.deposit(amount);
    }

    @Override
    public String getName() {
        return "PIX";
    }
}
