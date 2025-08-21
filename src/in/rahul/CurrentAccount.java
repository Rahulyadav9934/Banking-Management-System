package in.rahul;

class CurrentAccount extends BankAccount {
    private static final long serialVersionUID = 1L;
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, String accountHolder, double balance, double overdraftLimit) {
        super(accountNumber, accountHolder, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= (balance + overdraftLimit)) {
            balance -= amount;
            transactions.add("Withdrew: " + amount + " | Balance: " + balance);
        } else {
            transactions.add("Failed withdrawal of: " + amount + " | Overdraft limit exceeded");
        }
    }

    @Override
    public void accountType() {
        System.out.println("Account Type: Current");
    }
}
