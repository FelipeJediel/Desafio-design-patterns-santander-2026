package br.com.bankeasy.strategy;

import br.com.bankeasy.model.Account;

import java.math.BigDecimal;

public class TedTransferStrategy implements TransferStrategy {
    private static final BigDecimal FEE = new BigDecimal("10.00");

    @Override
    public void transfer(Account source, Account destination, BigDecimal amount) {
        source.withdraw(amount.add(FEE));
        destination.deposit(amount);
    }

    @Override
    public String getName() {
        return "TED (tarifa de R$ 10,00)";
    }
}
