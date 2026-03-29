package ExceptionHandling;

public class NestedExceptionEx6 {
	public static void main(String[] args) {
		try {
			int num = Integer.parseInt("123");
			System.out.println(num);
			//Inner try Block
			try {
				int a=10, b=2, c;
				c=a/b;
				System.out.println(c);
			} catch (ArithmeticException e) {
				System.out.println("Inner Catch: Can't divide by Zero");
			}
			
			
			//Another Inner try Block
			try {
			    int array[]= {10, 20, 30, 40};
			    System.out.println(array[2]);
			} catch (ArrayIndexOutOfBoundsException e) {
				System.out.println("Inner Catch: Invalid Array Index!");
			}
		} catch (NumberFormatException e) {
			System.out.println("Outer Catch: Invalid Number Format");
		}
	}

}
