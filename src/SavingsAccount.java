class SavingsAccount extends BankAccount {

    private final double interestRate;

    SavingsAccount(String name, double initialDeposit, double interestRate) {
        super(name, initialDeposit);
        this.interestRate = interestRate;
        System.out.println("Type    : Savings Account");
        System.out.println("Interest: " + (interestRate * 100) + "% per year");
    }

    void addMonthlyInterest() {
        double interestEarned = getBalance() * (interestRate / 12);
        deposit(interestEarned);
        addToHistory("Monthly interest added: Rs." + String.format("%.2f", interestEarned));
        System.out.println("Interest added: Rs." + String.format("%.2f", interestEarned));
    }

    void showYearlyProjection() {
        double projected = getBalance() * (1 + interestRate);
        System.out.println("Projected balance after 1 year: Rs." + String.format("%.2f", projected));
    }

    double getInterestRate() { return interestRate; }
}
