import java.util.ArrayList;
import java.util.HashMap;

public class BankService {
    private HashMap<String, Account> accounts;
    private ArrayList<Customer> customers;

    public BankService() {
        this.accounts = new HashMap<>();
        this.customers = new ArrayList<>();
    }

    // Add customer
    public void addCustomer(Customer customer) {
        customers.add(customer);
        System.out.println("✓ Customer added: " + customer.getName());
    }

    // Create account
    public void createAccount(String accountNumber, Customer customer, double initialBalance, String accountType) {
        Account account;
        if (accountType.equals("Savings")) {
            account = new SavingsAccount(accountNumber, customer, initialBalance, 3.5);
        } else if (accountType.equals("Checking")) {
            account = new CheckingAccount(accountNumber, customer, initialBalance, 500);
        } else {
            System.out.println("✗ Invalid account type!");
            return;
        }
        accounts.put(accountNumber, account);
        System.out.println("✓ Account created: " + accountNumber);
    }

    // Get account
    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    // List all accounts
    public void listAllAccounts() {
        System.out.println("\n=== All Accounts ===");
        for (Account account : accounts.values()) {
            System.out.println(account);
        }
    }

    // Deposit
    public void deposit(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account != null) {
            account.deposit(amount);
        } else {
            System.out.println("✗ Account not found!");
        }
    }

    // Withdraw
    public void withdraw(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account != null) {
            account.withdraw(amount);
        } else {
            System.out.println("✗ Account not found!");
        }
    }
}

