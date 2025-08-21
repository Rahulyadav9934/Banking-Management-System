package in.rahul;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        BankingSystem bank = new BankingSystem();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Banking System Menu ---");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Transfer");
            System.out.println("6. Show Balance");
            System.out.println("7. Show Transactions");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Account Number: ");
                    String sAccNum = sc.next();
                    System.out.print("Enter Holder Name: ");
                    String sHolder = sc.next();
                    System.out.print("Enter Initial Balance: ");
                    double sBalance = sc.nextDouble();
                    System.out.print("Enter Interest Rate: ");
                    double interest = sc.nextDouble();
                    bank.createSavingsAccount(sAccNum, sHolder, sBalance, interest);
                    System.out.println("Savings Account Created!");
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    String cAccNum = sc.next();
                    System.out.print("Enter Holder Name: ");
                    String cHolder = sc.next();
                    System.out.print("Enter Initial Balance: ");
                    double cBalance = sc.nextDouble();
                    System.out.print("Enter Overdraft Limit: ");
                    double overdraft = sc.nextDouble();
                    bank.createCurrentAccount(cAccNum, cHolder, cBalance, overdraft);
                    System.out.println("Current Account Created!");
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    String dAcc = sc.next();
                    System.out.print("Enter Amount: ");
                    double dAmount = sc.nextDouble();
                    bank.deposit(dAcc, dAmount);
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    String wAcc = sc.next();
                    System.out.print("Enter Amount: ");
                    double wAmount = sc.nextDouble();
                    bank.withdraw(wAcc, wAmount);
                    break;

                case 5:
                    System.out.print("Enter Sender Account: ");
                    String fromAcc = sc.next();
                    System.out.print("Enter Receiver Account: ");
                    String toAcc = sc.next();
                    System.out.print("Enter Amount: ");
                    double tAmount = sc.nextDouble();
                    bank.transfer(fromAcc, toAcc, tAmount);
                    break;

                case 6:
                    System.out.print("Enter Account Number: ");
                    String bAcc = sc.next();
                    bank.showBalance(bAcc);
                    break;

                case 7:
                    System.out.print("Enter Account Number: ");
                    String tAcc = sc.next();
                    bank.showTransactions(tAcc);
                    break;

                case 8:
                    System.out.println("Exiting... Data saved.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}

