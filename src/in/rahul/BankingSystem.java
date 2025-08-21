package in.rahul;

import java.io.*;
import java.util.*;

public class BankingSystem {
    private Map<String, BankAccount> accounts = new HashMap<>();
    private static final String FILE_NAME = "bank_data.ser";

    public BankingSystem() {
        loadData();
    }

    public void createSavingsAccount(String accNum, String holder, double balance, double interestRate) {
        accounts.put(accNum, new SavingsAccount(accNum, holder, balance, interestRate));
        saveData();
    }

    public void createCurrentAccount(String accNum, String holder, double balance, double overdraftLimit) {
        accounts.put(accNum, new CurrentAccount(accNum, holder, balance, overdraftLimit));
        saveData();
    }

    public BankAccount getAccount(String accNum) {
        return accounts.get(accNum);
    }

    public void deposit(String accNum, double amount) {
        BankAccount acc = accounts.get(accNum);
        if (acc != null) {
            acc.deposit(amount);
            saveData();
        } else {
            System.out.println("Account not found!");
        }
    }

    public void withdraw(String accNum, double amount) {
        BankAccount acc = accounts.get(accNum);
        if (acc != null) {
            acc.withdraw(amount);
            saveData();
        } else {
            System.out.println("Account not found!");
        }
    }

    public void transfer(String fromAcc, String toAcc, double amount) {
        BankAccount sender = accounts.get(fromAcc);
        BankAccount receiver = accounts.get(toAcc);
        if (sender != null && receiver != null) {
            sender.withdraw(amount);
            receiver.deposit(amount);
            sender.addTransaction("Transferred " + amount + " to " + toAcc);
            receiver.addTransaction("Received " + amount + " from " + fromAcc);
            saveData();
        } else {
            System.out.println("One or both accounts not found!");
        }
    }

    public void showTransactions(String accNum) {
        BankAccount acc = accounts.get(accNum);
        if (acc != null) {
            System.out.println("Transaction History for " + accNum);
            for (String t : acc.getTransactions()) {
                System.out.println(t);
            }
        } else {
            System.out.println("Account not found!");
        }
    }

    public void showBalance(String accNum) {
        BankAccount acc = accounts.get(accNum);
        if (acc != null) {
            System.out.println("Account Balance: " + acc.getBalance());
        } else {
            System.out.println("Account not found!");
        }
    }

    private void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(accounts);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private void loadData() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            accounts = (Map<String, BankAccount>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
