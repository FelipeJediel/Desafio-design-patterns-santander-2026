package br.com.bankeasy.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Account {
    private final String holder;
    private BigDecimal balance;

    public Account(String holder, BigDecimal initialBalance) {
        if (holder == null || holder.isBlank()) {
            throw new IllegalArgumentException("O titular e obrigatorio.");
        }
        if (initialBalance == null || initialBalance.signum() < 0) {
            throw new IllegalArgumentException("O saldo inicial nao pode ser negativo.");
        }
        this.holder = holder;
        this.balance = money(initialBalance);
    }

    public String getHolder() {
        return holder;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void deposit(BigDecimal amount) {
        validatePositiveAmount(amount);
        balance = balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        validatePositiveAmount(amount);
        if (balance.compareTo(amount) < 0) {
            throw new IllegalStateException("Saldo insuficiente.");
        }
        balance = balance.subtract(amount);
    }

    private void validatePositiveAmount(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("O valor deve ser positivo.");
        }
    }

    private BigDecimal money(BigDecimal value) {
        return value.setScale(2, RoundingMode.HALF_EVEN);
    }
}
