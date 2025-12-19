package Services;

import Entites.StatementPrinter;
import Entites.Transaction;
import Enums.TransactionType;
import Exceptions.InsufficientFundsException;
import Interfaces.AccountService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class AccountServiceImpl implements AccountService {
    private final List<Transaction> transactions;
    private final StatementPrinter statementPrinter;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    public int balance = 0;

    public AccountServiceImpl()
    {
        this.transactions = new ArrayList<>();
        this.statementPrinter = new StatementPrinter();
        String date = LocalDate.now().format(FORMATTER);
        transactions.add(new Transaction(date, 0, TransactionType.INITIAL, balance));
    }

    public AccountServiceImpl(int initialBalance)
    {
        this.transactions = new ArrayList<>();
        this.statementPrinter = new StatementPrinter();
        this.balance = initialBalance;
        String date = LocalDate.now().format(FORMATTER);
        transactions.add(new Transaction(date, 0, TransactionType.INITIAL, balance));
    }


    @Override
    public void deposit(int amount) {
        validateAmount(amount);
        String date = LocalDate.now().format(FORMATTER);
        balance += amount;
        transactions.add(new Transaction(date, amount, TransactionType.DEPOSIT, getBalance()));

    }

    @Override
    public void withdraw(int amount) {
        validateAmount(amount);
        validateSufficientFunds(amount);
        String date = LocalDate.now().format(FORMATTER);
        balance -= amount;
        transactions.add(new Transaction(date, amount, TransactionType.WITHDRAWAL, getBalance()));
    }

    @Override
    public void printStatement() {
        statementPrinter.print(transactions);
    }

    public int getBalance() {
        return balance;
    }

    void validateAmount(int amount)
    {
        if (amount <= 0)
        {
            throw new IllegalArgumentException("Amount deposit must be greater than 0");
        }
    }

    void validateSufficientFunds(int amount)
    {
        if (amount > balance)
        {
            throw new InsufficientFundsException(amount, balance);
        }
    }
}
