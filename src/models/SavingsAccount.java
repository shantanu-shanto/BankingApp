public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountNumber, Customer customer, double initialBalance, double interestRate) {
        super(accountNumber, customer, initialBalance, "Savings");
        this.interestRate = interestRate;
    }

    public void applyInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.println("✓ Interest Applied: $" + interest + " | New Balance: $" + balance);
    }

    @Override
    public String toString() {
        return super.toString() + " | Interest Rate: " + interestRate + "%";
    }
}

