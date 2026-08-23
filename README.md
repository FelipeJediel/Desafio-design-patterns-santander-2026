# BankEasy — Design Patterns com Java

Projeto desenvolvido para o desafio **Design Patterns com Java: Dos Clássicos
(GoF) ao Spring Framework**, da trilha Santander 2026 Java Backend na DIO.

O projeto simula operações de um banco digital e demonstra, em Java puro, o uso
dos padrões **Singleton**, **Strategy** e **Facade**.

## Padrões utilizados

### Singleton

A classe `AuditLogger` mantém uma única instância responsável por registrar as
operações do sistema. A implementação utiliza *Initialization-on-demand holder*,
que oferece inicialização preguiçosa e segurança em ambientes com múltiplas threads.

### Strategy

A interface `TransferStrategy` permite alterar a regra de transferência sem
modificar o restante do sistema:

- `PixTransferStrategy`: transfere sem tarifa;
- `TedTransferStrategy`: aplica uma tarifa fixa de R$ 10,00.

### Facade

A classe `BankingFacade` fornece uma interface simples para abrir contas,
depositar, transferir e consultar saldos, escondendo a interação entre
repositório, entidades, estratégias e auditoria.

## Estrutura do projeto

```text
src/main/java/br/com/bankeasy
├── Main.java
├── facade/BankingFacade.java
├── model/Account.java
├── repository/AccountRepository.java
├── singleton/AuditLogger.java
└── strategy
    ├── TransferStrategy.java
    ├── PixTransferStrategy.java
    └── TedTransferStrategy.java
```

## Tecnologias

- Java 17
- Maven
- Programação Orientada a Objetos
- Padrões de projeto GoF

## Como executar

Pré-requisitos: JDK 17 ou superior e Maven instalados.

```bash
mvn clean compile
java -cp target/classes br.com.bankeasy.Main
```

## Resultado esperado

Após registrar as operações, o programa apresenta os seguintes saldos:

```text
--- Saldos finais ---
Ana: R$ 1100.00
Carlos: R$ 590.00
```

## Possíveis melhorias

- Persistir as contas em um banco de dados;
- Criar novos tipos de transferência;
- Adicionar testes automatizados;
- Expor as operações por meio de uma API REST.
