package Calculator;

import java.util.Scanner;

public class SimpleCalculator {

	// Method for addition
	public static double add(double a, double b) {
		return a+b;
	}
	
	// Method for Subtraction
	public static double sub(double a, double b) {
		return a-b;
	}
	
	//Method for Multiplication
	public static double mul(double a, double b) {
		return a*b;
	}
	
	//Method for Division
	public static double div(double a, double b) {
		if(b==0) {
			System.out.println("Error: Division By Zero is not allowed");
			return 0;
		}
		return a/b;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	
		//Taking User Inputs
		System.out.println("Enter First Number");
		double num1 = sc.nextDouble();
		
		
		
		System.out.println("Enter second Number");
		double num2 = sc.nextDouble();
		
		System.out.println("Choose an operation:");
		System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.print("Enter your choice: ");
		int choice = sc.nextInt();
		double result =0;
		
		
		// Using Switch Case 
		switch (choice) {
        case 1:
            result = add(num1, num2);
            System.out.println("Result = " + result);
            break;
        case 2:
            result = sub(num1, num2);
            System.out.println("Result = " + result);
            break;
        case 3:
            result = mul(num1, num2);
            System.out.println("Result = " + result);
            break;
        case 4:
            result = div(num1, num2);
            System.out.println("Result = " + result);
            break;
        default:
            System.out.println("Invalid choice! Please try again.");
    }

       sc.close();

	}
}
