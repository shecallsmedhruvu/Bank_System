import java.util.ArrayList;

class Bank {

    private final String bankName;
    private final ArrayList<BankAccount> accounts;

    Bank(String bankName) {
        this.bankName = bankName;
        this.accounts = new ArrayList<>();
        System.out.println(bankName + " is now open!");
    }

    BankAccount createAccount(String name, double initialDeposit) {
        BankAccount account = new BankAccount(name, initialDeposit);
        accounts.add(account);
        return account;
    }

    SavingsAccount createSavingsAccount(String name, double initialDeposit, double interestRate) {
        SavingsAccount account = new SavingsAccount(name, initialDeposit, interestRate);
        accounts.add(account);
        return account;
    }

    BankAccount findAccount(String accountNumber) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        System.out.println("Account not found: " + accountNumber);
        return null;
    }

    void transfer(String fromAccNo, String toAccNo, double amount) {
        BankAccount from = findAccount(fromAccNo);
        BankAccount to   = findAccount(toAccNo);

        if (from == null || to == null) return;

        if (from.getBalance() < amount) {
            System.out.println("Insufficient funds for transfer!");
            return;
        }

        from.withdraw(amount);
        to.deposit(amount);
        from.addToHistory("Transferred Rs." + amount + " to " + toAccNo);
        to.addToHistory("Received Rs." + amount + " from " + fromAccNo);
        System.out.println("Transferred Rs." + amount + " from " + fromAccNo + " to " + toAccNo);
    }

    void listAllAccounts() {
        System.out.println("\nAll Accounts in " + bankName);
        System.out.println("══════════════════════════════════════");
        if (accounts.isEmpty()) {
            System.out.println("  No accounts yet.");
        } else {
            for (BankAccount acc : accounts) {
                System.out.println("  " + acc.getAccountNumber()
                        + " | " + acc.getOwnerName()
                        + " | Rs." + acc.getBalance());
            }
        }
        System.out.println("══════════════════════════════════════");
    }

    void showTotalDeposits() {
        double total = 0;
        for (BankAccount acc : accounts) {
            total += acc.getBalance();
        }
        System.out.println("Total deposits in " + bankName + ": Rs." + total);
    }

    String getBankName() { return bankName; }
}
