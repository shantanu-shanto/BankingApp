public class Account {
    protected String accountNumber;
    protected Customer customer;
    protected double balance;
    protected String accountType;

    public Account(String accountNumber, Customer customer, double initialBalance, String accountType) {
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = initialBalance;
        this.accountType = accountType;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✓ Deposited: $" + amount + " | New Balance: $" + balance);
        } else {
            System.out.println("✗ Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("✓ Withdrawn: $" + amount + " | New Balance: $" + balance);
        } else {
            System.out.println("✗ Invalid withdrawal amount or insufficient balance!");
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNumber='" + accountNumber + '\'' +
                ", customer=" + customer.getName() +
                ", balance=$" + balance +
                ", accountType='" + accountType + '\'' +
                '}';
    }
}
