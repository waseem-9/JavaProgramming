package FlowControl;
import java.util.*;
//🔹 Example 4: Grade System
public class SwitchExample4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter your Grade");
		char grade=sc.next().charAt(0);
		
		switch(grade) {
		case 'A':System.out.println("Excellent!");
		break;
		case 'B': System.out.println("Good Job");
		break;
		case 'C': System.out.println("Well done");
		break;
		case 'D':System.out.println("work Hard");
		break;
		case 'F': System.out.println("Fail");
		break;
		default: System.out.println("Invalid Grade");
		}
		
	}
}
