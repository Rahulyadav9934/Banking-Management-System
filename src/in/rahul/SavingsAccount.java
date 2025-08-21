package in.rahul;


class SavingsAccount extends BankAccount {
    private static final long serialVersionUID = 1L;
    private double interestRate;

    public SavingsAccount(String accountNumber, String accountHolder, double balance, double interestRate) {
        super(accountNumber, accountHolder, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void accountType() {
        System.out.println("Account Type: Savings");
    }

    public void applyInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        transactions.add("Interest applied: " + interest + " | Balance: " + balance);
    }
}
