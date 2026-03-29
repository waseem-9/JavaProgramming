package FlowControl;

import java.util.Scanner;

//🔐 Example: Password Verification with do...while
public class DoWhileLoopExample1 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		String password="Java123";
		String input;
		
		do{
			System.out.println("Enter passowrd");
			input=sc.nextLine();
			if(!input.equals(password)) {
				System.out.println("Incorrect Password , Please try again");
			}
		}while(!input.equals(password));
		System.out.println("Access Granted!");
	}
}
