import java.util.Scanner;

// Class representing a bank account
class BankAccount {
    private String accountHolder;
    private String accountNumber;
    private double balance;

    // Constructor
    public BankAccount(String accountHolder, String accountNumber, double initialBalance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✅ Amount Deposited Successfully!");
        } else {
            System.out.println("❌ Invalid Deposit Amount!");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("✅ Amount Withdrawn Successfully!");
        } else {
            System.out.println("❌ Insufficient Balance or Invalid Amount!");
        }
    }

    // Display account details
    public void displayAccountDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: ₹" + balance);
    }

    // Check balance
    public void checkBalance() {
        System.out.println("💰 Current Balance: ₹" + balance);
    }
}

// Main class with menu
public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = null;
        int choice;

        System.out.println("===================================");
        System.out.println("     Welcome to XYZ Bank System");
        System.out.println("===================================");

        while (true) {
            System.out.println("\n----- MENU -----");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Display Account Details");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Account Number: ");
                    String number = sc.nextLine();
                    System.out.print("Enter Initial Deposit Amount: ");
                    double balance = sc.nextDouble();
                    account = new BankAccount(name, number, balance);
                    System.out.println("🎉 Account Created Successfully!");
                    break;

                case 2:
                    if (account == null) {
                        System.out.println("⚠️ Please create an account first!");
                    } else {
                        System.out.print("Enter amount to deposit: ");
                        double depositAmount = sc.nextDouble();
                        account.deposit(depositAmount);
                    }
                    break;

                case 3:
                    if (account == null) {
                        System.out.println("⚠️ Please create an account first!");
                    } else {
                        System.out.print("Enter amount to withdraw: ");
                        double withdrawAmount = sc.nextDouble();
                        account.withdraw(withdrawAmount);
                    }
                    break;

                case 4:
                    if (account == null) {
                        System.out.println("⚠️ Please create an account first!");
                    } else {
                        account.checkBalance();
                    }
                    break;

                case 5:
                    if (account == null) {
                        System.out.println("⚠️ Please create an account first!");
                    } else {
                        account.displayAccountDetails();
                    }
                    break;

                case 6:
                    System.out.println("🙏 Thank you for using XYZ Bank!");
                    System.out.println("Have a great day!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid Choice! Please try again.");
            }
        }
    }
}
