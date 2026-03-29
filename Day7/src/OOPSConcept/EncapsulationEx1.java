package OOPSConcept;

//🔹 Real-Life Example
//Think of your ATM card (bank account):
class Bank_Account {
    // Step 1: private variables (hidden data)
    private String accountHolder;
    private String accountNumber;
    private double balance;

    // Step 2: constructor to initialize object
    public Bank_Account(String accountHolder, String accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Step 3: public getter methods (read-only access)
    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    // Step 4: public setter methods (write access – optional)
    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    // Notice: No setBalance() → to protect balance from direct changes

    // Step 5: business logic methods (controlled access)
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: ₹" + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: ₹" + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }
}

public class EncapsulationEx1 {

	public static void main(String[] args) {
        // Create account (Encapsulation: fields are hidden)
        Bank_Account acc = new Bank_Account("Shaik Waseem", "ACC12345", 5000);

        // Accessing details via getters
        System.out.println("Account Holder: " + acc.getAccountHolder());
        System.out.println("Account Number: " + acc.getAccountNumber());
        System.out.println("Balance: ₹" + acc.getBalance());

        // Using controlled methods instead of direct balance change
        acc.deposit(2000);
        acc.withdraw(1000);

        // Updated balance
        System.out.println("Final Balance: ₹" + acc.getBalance());
    }
}
