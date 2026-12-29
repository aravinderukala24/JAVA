package EXPERIMENT3;

class BankAccount {

    // Private field
    private double balance;

    // Constructor
    BankAccount(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
    }

    // Accessor (Getter)
    public double getBalance() {
        return balance;
    }

    // Mutator (Setter)
    public void setBalance(double amount) {
        if (amount >= 0) {
            balance = amount;
        } else {
            System.out.println("Invalid balance! Cannot be negative.");
        }
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Invalid withdrawal!");
        }
    }
}

// Driver class
public class Main {
    public static void main(String[] args) {

        BankAccount b1 = new BankAccount(10000);

        System.out.println("Initial Balance: " + b1.getBalance());

        // Test 1: Valid deposit
        b1.deposit(2000);
        System.out.println("Balance: " + b1.getBalance());

        // Test 2: Valid withdrawal
        b1.withdraw(3000);
        System.out.println("Balance: " + b1.getBalance());

        // Test 3: Negative balance
        b1.setBalance(-500);
        System.out.println("Balance: " + b1.getBalance());

        // Test 4: Withdrawal greater than balance
        b1.withdraw(20000);
        System.out.println("Balance: " + b1.getBalance());

        // Test 5: Negative deposit
        b1.deposit(-1000);
        System.out.println("Balance: " + b1.getBalance());

        // Test 6: Direct access is not allowed
        // b1.balance = -5000;  // Compilation error

    }
}
