package ExceptionHandling;

public class FinallyExample5 {

	public static void main(String[] args) {
		try {
			int a=10, b=0, c;
			c=a/b;
			System.out.println(c);
		} catch (ArithmeticException e) {
			// TODO: handle exception
			System.out.println("Exception Caught");
		}finally {
			System.out.println("Finally Block always Executes");
		}
	}
}
