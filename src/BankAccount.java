import java.util.ArrayList;

class BankAccount {

    private final String ownerName;
    private final String accountNumber;
    private double balance;
    private final ArrayList<String> transactionHistory;

    BankAccount(String name, double initialDeposit) {
        this.ownerName = name;
        this.balance = initialDeposit;
        this.accountNumber = "ACC" + (int) (Math.random() * 9000 + 1000);
        this.transactionHistory = new ArrayList<>();

        transactionHistory.add("Account opened with Rs." + initialDeposit);

        System.out.println("Account created!");
        System.out.println("Owner  : " + ownerName);
        System.out.println("AccNo  : " + accountNumber);
        System.out.println("Balance: Rs." + balance);
    }

    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        transactionHistory.add("Deposited Rs." + amount);
        System.out.println("Deposited Rs." + amount + " | Balance: Rs." + balance);
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds! Balance: Rs." + balance);
            return;
        }
        balance -= amount;
        transactionHistory.add("Withdrew Rs." + amount);
        System.out.println("Withdrew Rs." + amount + " | Balance: Rs." + balance);
    }

    void printHistory() {
        System.out.println("\nTransaction History for " + ownerName);
        System.out.println("─────────────────────────────");
        for (int i = 0; i < transactionHistory.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + transactionHistory.get(i));
        }
        System.out.println("─────────────────────────────");
    }

    void checkBalance() {
        System.out.println(ownerName + " | Acc: " + accountNumber + " | Balance: Rs." + balance);
    }

    void addToHistory(String entry) {
        transactionHistory.add(entry);
    }

    String getOwnerName()    { return ownerName; }
    String getAccountNumber() { return accountNumber; }
    double getBalance()       { return balance; }
}
