import java.util.ArrayList;
import java.util.Scanner;

class ATM {
    private double balance;
    private int pin;
    private ArrayList<String> history;

    // Constructor
    public ATM(double balance, int pin) {
        this.balance = balance;
        this.pin = pin;
        this.history = new ArrayList<>();
    }

    // PIN Validation
    public boolean validatePin(int enteredPin) {
        return this.pin == enteredPin;
    }

    // Check Balance
    public double getBalance() {
        history.add("Checked Balance: " + balance);
        return balance;
    }

    // Deposit Money
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }
        balance += amount;
        history.add("Deposited: " + amount);
        System.out.println("Amount Deposited Successfully.");
    }

    // Withdraw Money
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
        } else if (amount > balance) {
            System.out.println("Insufficient Balance!");
        } else {
            balance -= amount;
            history.add("Withdrawn: " + amount);
            System.out.println("Amount Withdrawn Successfully.");
        }
    }

    // Show Transaction History
    public void showHistory() {
        System.out.println("\n----- Transaction History -----");
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (String record : history) {
                System.out.println(record);
            }
        }
    }
}

public class ATM_Machine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Creating an ATM object with initial balance & PIN
        ATM atm = new ATM(1000.0, 1234);

        System.out.print("Enter your ATM PIN: ");
        int enteredPin = sc.nextInt();

        if (!atm.validatePin(enteredPin)) {
            System.out.println("Incorrect PIN! Access Denied.");
            return;
        }

        int choice;

        do {
            System.out.println("\n===== ATM Menu =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Your Balance: " + atm.getBalance());
                    break;

                case 2:
                    System.out.print("Enter Amount to Deposit: ");
                    double depositAmount = sc.nextDouble();
                    atm.deposit(depositAmount);
                    break;

                case 3:
                    System.out.print("Enter Amount to Withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    atm.withdraw(withdrawAmount);
                    break;

                case 4:
                    atm.showHistory();
                    break;

                case 5:
                    System.out.println("Thank you for using the ATM!");
                    break;

                default:
                    System.out.println("Invalid Choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
