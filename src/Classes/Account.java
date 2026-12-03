package Classes;
import Additions.*;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    private final String id;
    private double balance;
    private final List<Transaction> transactions = new ArrayList<>();

    public Account(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
    public double getBalance() {
        return balance;
    }
    public double deposit(double amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Сумма должна быть больше 0, получено: " + amount);
        }
        balance += amount;
        transactions.add(new Transaction(TransactionType.DEPOSIT, amount));
        return balance;
    }
    public double withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new InvalidAmountException("Сумма должна быть больше 0, получено: " + amount);
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Недостаточно средств: баланс " + balance + ", запрошено " + amount);
        }
        balance -= amount;
        transactions.add(new Transaction(TransactionType.WITHDRAWAL, amount));
        return balance;
    }

    public abstract String getAccountType();

    public List<Transaction> getTransactions() {
        return new ArrayList<>(transactions);
    }


    @Override
    public String toString(){
        return id+ ": " + balance;
    }
}
