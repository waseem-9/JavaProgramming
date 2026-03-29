package FlowControl;

//🔹 Example 2: Calculator Using Switch
public class SwitchExample2 {

	public static void main(String[] args) {
		int a=10;
		int b=15;
		char operator='+';
		switch(operator) {
		case '+': System.out.println(a+b);
		break;
		case '-': System.out.println(a-b);
		break;
		case '*': System.out.println(a*b);
		break;
		case '/': System.out.println(a/b);
		break;
		case '%': System.out.println(a%b);
		break;
		default: System.out.println("Invalid operator");
		}
		
	}
}
