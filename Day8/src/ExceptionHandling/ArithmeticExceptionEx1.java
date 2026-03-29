package ExceptionHandling;


public class ArithmeticExceptionEx1 {

	public static void main(String[] args) {
		try {
			int a=10, b=0, c;
			c=a/b;               //risky code
			System.out.println(c);
		} catch (ArithmeticException e) {
			// TODO: handle exception
			System.out.println("Error: Cannot divide by zero!");
		}
	}
}
