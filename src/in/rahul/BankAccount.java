package in.rahul;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

abstract class BankAccount implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String accountNumber;
    protected String accountHolder;
    protected double balance;
    protected List<String> transactions;

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.transactions = new ArrayList<>();
        transactions.add("Account created with balance: " + balance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        transactions.add("Deposited: " + amount + " | Balance: " + balance);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            transactions.add("Withdrew: " + amount + " | Balance: " + balance);
        } else {
            transactions.add("Failed withdrawal of: " + amount + " | Insufficient balance");
        }
    }

    public void addTransaction(String detail) {
        transactions.add(detail);
    }

    public List<String> getTransactions() {
        return transactions;
    }

    public abstract void accountType();
}
