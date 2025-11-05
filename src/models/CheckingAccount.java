public class CheckingAccount extends Account {
    private double overdraftLimit;

    public CheckingAccount(String accountNumber, Customer customer, double initialBalance, double overdraftLimit) {
        super(accountNumber, customer, initialBalance, "Checking");
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= (balance + overdraftLimit)) {
            balance -= amount;
            System.out.println("✓ Withdrawn: $" + amount + " | New Balance: $" + balance);
        } else {
            System.out.println("✗ Exceeds overdraft limit!");
        }
    }

    @Override
    public String toString() {
        return super.toString() + " | Overdraft Limit: $" + overdraftLimit;
    }
}
