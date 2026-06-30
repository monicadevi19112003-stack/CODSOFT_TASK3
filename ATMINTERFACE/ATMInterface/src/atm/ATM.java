package atm;
import java.util.Scanner;

public class ATM {

    private BankAccount account;

    // Constructor
    public ATM(BankAccount account) {
        this.account = account;
    }
    public void displayMenu() {

        Scanner sc = new Scanner(System.in);
        System.out.println("========== ATM ==========");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        switch (choice) {

        case 1:
            // Check Balance
            account.checkBalance();
            break;

        case 2:
            // Deposit Money
            System.out.print("Enter amount to deposit: ₹");
            double depositAmount = sc.nextDouble();

            if (depositAmount > 0) {
                account.deposit(depositAmount);
            } else {
                System.out.println("Invalid amount.");
            }
            break;

        case 3:
            // Withdraw Money
            System.out.print("Enter amount to withdraw: ₹");
            double withdrawAmount = sc.nextDouble();

            if (withdrawAmount > 0) {
                account.withdraw(withdrawAmount);
            } else {
                System.out.println("Invalid amount.");
            }
            break;

        case 4:
            // Exit
            System.out.println("Thank you for using the ATM.");
            System.exit(0);
            break;

        default:
            // Invalid Choice
            System.out.println("Invalid choice. Please try again.");
        }

    }

}