package br.com.bankeasy.facade;

import br.com.bankeasy.model.Account;
import br.com.bankeasy.repository.AccountRepository;
import br.com.bankeasy.singleton.AuditLogger;
import br.com.bankeasy.strategy.TransferStrategy;

import java.math.BigDecimal;

public class BankingFacade {
    private final AccountRepository repository;
    private final AuditLogger logger;

    public BankingFacade() {
        this.repository = new AccountRepository();
        this.logger = AuditLogger.getInstance();
    }

    public void openAccount(String holder, BigDecimal initialBalance) {
        if (repository.findByHolder(holder).isPresent()) {
            throw new IllegalArgumentException("A conta ja existe.");
        }
        repository.save(new Account(holder, initialBalance));
        logger.log("Conta criada para " + holder + ".");
    }

    public void deposit(String holder, BigDecimal amount) {
        Account account = findAccount(holder);
        account.deposit(amount);
        logger.log("Deposito de R$ " + amount + " para " + holder + ".");
    }

    public void transfer(String sourceHolder, String destinationHolder,
                         BigDecimal amount, TransferStrategy strategy) {
        Account source = findAccount(sourceHolder);
        Account destination = findAccount(destinationHolder);

        strategy.transfer(source, destination, amount);
        logger.log("Transferencia via " + strategy.getName() + " de "
                + sourceHolder + " para " + destinationHolder + ".");
    }

    public BigDecimal getBalance(String holder) {
        return findAccount(holder).getBalance();
    }

    private Account findAccount(String holder) {
        return repository.findByHolder(holder)
                .orElseThrow(() -> new IllegalArgumentException("Conta nao encontrada: " + holder));
    }
}
