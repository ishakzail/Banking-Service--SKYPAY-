import Exceptions.InsufficientFundsException;
import Services.AccountServiceImpl;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Test 1: Normal operations ===");
        testNormalOperations();

        System.out.println("\n=== Test 2: Starting with negative balance (credit) ===");
        testNegativeInitialBalance();

        System.out.println("\n=== Test 3: Withdrawal exceeding balance ===");
        testInsufficientFunds();

        System.out.println("\n=== Test 4: Invalid amount (zero/negative) ===");
        testInvalidAmount();

        System.out.println("\n=== Test 5: Withdrawal from negative balance ===");
        testWithdrawFromNegativeBalance();
    }

    static void testNormalOperations() {
        try {
            AccountServiceImpl account = new AccountServiceImpl();
            account.deposit(1000);
            account.deposit(500);
            account.withdraw(300);

            account.printStatement();
            System.out.println("\nCurrent balance: " + account.getBalance());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void testNegativeInitialBalance() {
        try {
            // Start with -500 (like a debt/credit)
            AccountServiceImpl account = new AccountServiceImpl(-500);
            System.out.println("Starting with initial balance: -500");
            
            account.deposit(1000);  // Balance becomes 500
            account.deposit(200);   // Balance becomes 700

            account.printStatement();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void testInsufficientFunds() {
        try {
            AccountServiceImpl account = new AccountServiceImpl();
            account.deposit(500);
            
            // Print statement BEFORE risky withdrawal
            System.out.println("Before withdrawal attempt:");
            account.printStatement();
            
            System.out.println("\nAttempting to withdraw 1000...");
            account.withdraw(1000);  // Should throw InsufficientFundsException

            System.out.println("\nCurrent balance: " + account.getBalance());
        } catch (InsufficientFundsException e) {
            System.out.println("Caught InsufficientFundsException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void testInvalidAmount() {
        try {
            AccountServiceImpl account = new AccountServiceImpl();
            account.deposit(0);  // Should throw IllegalArgumentException
        } catch (IllegalArgumentException e) {
            System.out.println("Caught IllegalArgumentException: " + e.getMessage());
        }

        try {
            AccountServiceImpl account = new AccountServiceImpl();
            account.deposit(-100);  // Should throw IllegalArgumentException
        } catch (IllegalArgumentException e) {
            System.out.println("Caught IllegalArgumentException: " + e.getMessage());
        }
    }

    static void testWithdrawFromNegativeBalance() {
        try {
            // Start with negative balance
            AccountServiceImpl account = new AccountServiceImpl(-500);
            System.out.println("Starting with initial balance: -500");
            
            System.out.println("Attempting to withdraw 100 from negative balance...");
            account.withdraw(100);  // Should fail: 100 > -500

            account.printStatement();
        } catch (InsufficientFundsException e) {
            System.out.println("Caught InsufficientFundsException: " + e.getMessage());
            System.out.println("(Cannot withdraw when balance is negative - must deposit first!)");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}