package br.com.bankeasy;

import br.com.bankeasy.facade.BankingFacade;
import br.com.bankeasy.strategy.PixTransferStrategy;
import br.com.bankeasy.strategy.TedTransferStrategy;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        BankingFacade bank = new BankingFacade();

        bank.openAccount("Ana", new BigDecimal("1000.00"));
        bank.openAccount("Carlos", new BigDecimal("500.00"));

        bank.deposit("Ana", new BigDecimal("200.00"));
        bank.transfer("Ana", "Carlos", new BigDecimal("150.00"),
                new PixTransferStrategy());
        bank.transfer("Carlos", "Ana", new BigDecimal("50.00"),
                new TedTransferStrategy());

        System.out.println("\n--- Saldos finais ---");
        System.out.println("Ana: R$ " + bank.getBalance("Ana"));
        System.out.println("Carlos: R$ " + bank.getBalance("Carlos"));
    }
}
