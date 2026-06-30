package atm;

public class BankAccount {

    private double balance;

    // Constructor
    public BankAccount(double balance) {
        this.balance = balance;
    }

    // Deposit
    public void deposit(double amount) {
        balance = balance + amount;
        System.out.println("₹" + amount + " deposited successfully.");
    }

    // Withdraw
    public void withdraw(double amount) {

        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Please collect your cash.");
            System.out.println("₹" + amount + " withdrawn successfully.");
        } else {
            System.out.println("Insufficient Balance.");
        }
    }

    // Check Balance
    public void checkBalance() {
        System.out.println("Current Balance : ₹" + balance);
    }
}