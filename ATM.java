import java.util.ArrayList;
import java.util.Scanner;

class BankAccount {
    private int balance;
    private String accountHolderName;

    public BankAccount(String name) {
        this.accountHolderName = name;
        this.balance = 0;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setBalance(int b) {
        if (b >= 0) {
            balance = b;
        } else {
            System.out.println("Invalid balance");
        }
    }

    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited successfully");
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    public void withdraw(int amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }

    public void showBalance() {
        System.out.println("\n" + "+" + "-".repeat(30) + "+" + "-".repeat(25) + "+");
        System.out.printf("| %-28s | %-23s |\n", "Name", "Current Balance");
        System.out.println("+" + "-".repeat(30) + "+" + "-".repeat(25) + "+");
        System.out.printf("| %-28s | %-23.2f |\n", accountHolderName, (double) balance);
        System.out.println("+" + "-".repeat(30) + "+" + "-".repeat(25) + "+");
    }
}

public class ATM {

    static ArrayList<BankAccount> accounts = new ArrayList<>();
    static final int COMMON_PIN = 221100; 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        accounts.add(new BankAccount("Waqas"));
        accounts.get(0).setBalance(2120000);
        accounts.add(new BankAccount("Faizan"));
        accounts.get(1).setBalance(1330000);
        accounts.add(new BankAccount("Shayan"));
        accounts.get(2).setBalance(11120000);

        if (!verifyPin(sc)) {
            sc.close();
            return;
        }

        BankAccount currentUser = selectUser(sc);
        if (currentUser == null) {
            System.out.println("User not found. Exiting...");
            sc.close();
            return;
        }

        while (true) {
            System.out.println("\n=== ATM MENU ===");
            System.out.println("Welcome: " + currentUser.getAccountHolderName());
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Add New User");
            System.out.println("5. Remove User");
            System.out.println("6. Switch User");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();  

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    int dep = sc.nextInt();
                    currentUser.deposit(dep);
                    break;
                case 2:
                    System.out.print("Enter withdraw amount: ");
                    int wit = sc.nextInt();
                    currentUser.withdraw(wit);
                    break;
                case 3:
                    currentUser.showBalance();
                    break;
                case 4:
                    addNewUser(sc);
                    break;
                case 5:
                    removeUser(sc);
                    break;
                case 6:
                    currentUser = selectUser(sc);
                    if (currentUser == null) {
                        System.out.println("User not found. Exiting...");
                        sc.close();
                        return;
                    }
                    break;
                case 7:
                    System.out.println("Thank you for using ATM");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    public static boolean verifyPin(Scanner sc) {
        int enteredPin;
        int choice;

        while (true) {
            System.out.println("=================================");
            System.out.println("     WELCOME TO MY BANK");
            System.out.println(" Secure ATM Banking System");
            System.out.println("=================================");
            System.out.println("\nEnter your PIN:");
            enteredPin = sc.nextInt();
            sc.nextLine();

            if (enteredPin == COMMON_PIN) {
                System.out.println("PIN Verified Successfully!");
                return true;
            } else {
                System.out.println("Incorrect PIN");
                System.out.println("Press 1 to Exit");
                System.out.println("Press any other number to Try Again");
                choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    System.out.println("Program Ended");
                    return false;
                }
            }
        }
    }

    public static BankAccount selectUser(Scanner sc) {
        if (accounts.isEmpty()) {
            System.out.println("No users available. Please add a user first.");
            return null;
        }

        System.out.println("\n" + "+" + "-".repeat(30) + "+");
        System.out.printf("| %-28s |\n", "Available Users");
        System.out.println("+" + "-".repeat(30) + "+");

        for (int i = 0; i < accounts.size(); i++) {
            System.out.printf("| %-2d. %-24s |\n", (i + 1), accounts.get(i).getAccountHolderName());
        }
        System.out.println("+" + "-".repeat(30) + "+");

        System.out.print("Select user number: ");
        int userChoice = sc.nextInt();
        sc.nextLine();

        if (userChoice >= 1 && userChoice <= accounts.size()) {
            return accounts.get(userChoice - 1);
        } else {
            System.out.println("Invalid selection!");
            return null;
        }
    }

    public static void addNewUser(Scanner sc) {
        System.out.print("Enter new user name: ");
        String newName = sc.nextLine().trim();

        if (newName.isEmpty()) {
            System.out.println("Error: User name cannot be empty!");
            return;
        }

        for (BankAccount acc : accounts) {
            if (acc.getAccountHolderName().equalsIgnoreCase(newName)) {
                System.out.println("Error: User '" + newName + "' already exists!");
                return;
            }
        }

        accounts.add(new BankAccount(newName));
        System.out.println("User '" + newName + "' added successfully!");
        System.out.println("Default PIN for all users: " + COMMON_PIN);
    }

    public static void removeUser(Scanner sc) {
        if (accounts.isEmpty()) {
            System.out.println("No users to remove.");
            return;
        }

        System.out.print("Enter user name to remove: ");
        String removeName = sc.nextLine().trim();

        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getAccountHolderName().equalsIgnoreCase(removeName)) {
                accounts.remove(i);
                System.out.println("User '" + removeName + "' removed successfully!");
                return;
            }
        }
        System.out.println("User '" + removeName + "' not found.");
    }
}