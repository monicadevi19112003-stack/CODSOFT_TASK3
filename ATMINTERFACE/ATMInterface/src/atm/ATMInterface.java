package atm;

public class ATMInterface {

    public static void main(String[] args) {

        // Create Bank Account with initial balance
        BankAccount account = new BankAccount(10000);

        // Create ATM object
        ATM atm = new ATM(account);

        // Display ATM Menu
        atm.displayMenu();

    }

}