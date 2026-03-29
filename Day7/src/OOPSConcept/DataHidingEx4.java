package OOPSConcept;


class BankAccount {
    private double balance;

    // getter
    public double getBalance() {
        return balance;
    }

    // deposit method (setter style)
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // withdraw method (setter style with condition)
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient funds or invalid amount!");
        }
    }
}


public class DataHidingEx4 {
	public static void main(String[] args) {
        BankAccount acc = new BankAccount();

        acc.deposit(1000);
        acc.withdraw(500);
        System.out.println("Remaining Balance: " + acc.getBalance());

        acc.withdraw(1000);  // ❌ insufficient funds
    }

}
