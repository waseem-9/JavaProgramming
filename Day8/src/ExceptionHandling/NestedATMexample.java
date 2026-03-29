package ExceptionHandling;

import java.util.Scanner;

public class NestedATMexample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Outer Block
            System.out.print("Enter ATM PIN: ");
            int pin = sc.nextInt();

            // Inner Block 1: PIN check
            try {
                if (pin != 1234) {
                    throw new SecurityException("Invalid PIN Entered");
                } else {
                    System.out.println("PIN Verified ✅");

                    // Inner Block 2: Withdrawal only if PIN is correct
                    try {
                        System.out.print("Enter Withdrawal amount: ");
                        int amount = sc.nextInt();
                        int balance = 5000;

                        if (amount > balance) {
                            throw new ArithmeticException("Insufficient Balance");
                        } else {
                            System.out.println("Transaction Successful ✅");
                            System.out.println("Remaining Balance: " + (balance - amount));
                        }
                    } catch (ArithmeticException e) {
                        System.out.println("Inner Catch Transaction: " + e.getMessage());
                    }
                }
            } catch (SecurityException e) {
                System.out.println("Inner Catch PIN: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Outer Block, System Failure: " + e);
        } finally {
            System.out.println("ATM session ended. Please take your card.");
        }

        sc.close();
    }
}
