public class Main {
    public static void main(String[] args) {
        // Create bank service
        BankService bank = new BankService();

        // Create customers
        Customer customer1 = new Customer("C001", "Ali Khan", "ali@email.com");
        Customer customer2 = new Customer("C002", "Fatima Ahmed", "fatima@email.com");

        // Add customers
        bank.addCustomer(customer1);
        bank.addCustomer(customer2);

        // Create accounts
        bank.createAccount("ACC001", customer1, 5000, "Savings");
        bank.createAccount("ACC002", customer2, 3000, "Checking");

        // Display all accounts
        bank.listAllAccounts();

        // Perform transactions
        System.out.println("\n=== Transactions ===");
        bank.deposit("ACC001", 1000);
        bank.withdraw("ACC001", 500);

        // Apply interest to savings
        Account savingsAccount = bank.getAccount("ACC001");
        if (savingsAccount instanceof SavingsAccount) {
            ((SavingsAccount) savingsAccount).applyInterest();
        }

        bank.deposit("ACC002", 2000);
        bank.withdraw("ACC002", 3500); // Using overdraft

        // Final account details
        bank.listAllAccounts();
    }
}

