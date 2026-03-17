import java.util.Scanner;

class Main {

    static final Bank bank = new Bank("Dhruv's Bank");
    static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("       WELCOME TO DHRUV'S BANK");
        System.out.println("========================================");

        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Enter your choice: ");
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1": createAccount();         break;
                case "2": createSavingsAccount();  break;
                case "3": depositMoney();           break;
                case "4": withdrawMoney();          break;
                case "5": transferMoney();          break;
                case "6": checkBalance();           break;
                case "7": showHistory();            break;
                case "8": bank.listAllAccounts();   break;
                case "9":
                    System.out.println("\nThank you for using Dhruv's Bank. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-9.");
            }
            System.out.println();
        }

        scanner.close();
    }

    static void printMenu() {
        System.out.println("\n========================================");
        System.out.println("             DHRUV'S BANK");
        System.out.println("========================================");
        System.out.println("  1. Create Normal Account");
        System.out.println("  2. Create Savings Account");
        System.out.println("  3. Deposit Money");
        System.out.println("  4. Withdraw Money");
        System.out.println("  5. Transfer Between Accounts");
        System.out.println("  6. Check Balance");
        System.out.println("  7. Transaction History");
        System.out.println("  8. List All Accounts");
        System.out.println("  9. Exit");
        System.out.println("========================================");
    }

    static void createAccount() {
        System.out.print("\nEnter owner name: ");
        String name = scanner.nextLine();
        System.out.print("Enter initial deposit (Rs.): ");
        double amount = Double.parseDouble(scanner.nextLine());
        bank.createAccount(name, amount);
    }

    static void createSavingsAccount() {
        System.out.print("\nEnter owner name: ");
        String name = scanner.nextLine();
        System.out.print("Enter initial deposit (Rs.): ");
        double amount = Double.parseDouble(scanner.nextLine());
        System.out.print("Enter interest rate (e.g. 0.06 for 6%): ");
        double rate = Double.parseDouble(scanner.nextLine());
        bank.createSavingsAccount(name, amount, rate);
    }

    static void depositMoney() {
        BankAccount acc = promptForAccount();
        if (acc == null) return;
        System.out.print("Enter amount to deposit (Rs.): ");
        double amount = Double.parseDouble(scanner.nextLine());
        acc.deposit(amount);
    }

    static void withdrawMoney() {
        BankAccount acc = promptForAccount();
        if (acc == null) return;
        System.out.print("Enter amount to withdraw (Rs.): ");
        double amount = Double.parseDouble(scanner.nextLine());
        acc.withdraw(amount);
    }

    static void transferMoney() {
        System.out.print("\nEnter YOUR account number: ");
        String fromNo = scanner.nextLine();
        System.out.print("Enter RECEIVER account number: ");
        String toNo = scanner.nextLine();
        System.out.print("Enter amount to transfer (Rs.): ");
        double amount = Double.parseDouble(scanner.nextLine());
        bank.transfer(fromNo, toNo, amount);
    }

    static void checkBalance() {
        BankAccount acc = promptForAccount();
        if (acc == null) return;
        acc.checkBalance();
    }

    static void showHistory() {
        BankAccount acc = promptForAccount();
        if (acc == null) return;
        acc.printHistory();
    }

    /** Shared helper: prompt for an account number and return the account (or null). */
    static BankAccount promptForAccount() {
        System.out.print("\nEnter account number: ");
        String accNo = scanner.nextLine();
        BankAccount acc = bank.findAccount(accNo);
        if (acc == null) System.out.println("Account not found.");
        return acc;
    }
}
