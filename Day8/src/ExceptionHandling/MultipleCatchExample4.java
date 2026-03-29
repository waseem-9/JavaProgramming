package ExceptionHandling;

public class MultipleCatchExample4 {
	public static void main(String[] args) {
		try {
			int a=10, b=2, c;
			c=a/b;
			System.out.println(c);
			
			
			int array[]= {10, 20, 30, 40,};
			System.out.println(array[5]);
			
			
			String name="rahul";
			System.out.println(name.toUpperCase());
			
		} catch (ArithmeticException e) {
			// TODO: handle exception
			System.out.println("Error: Cannot divide by zero!");
		}catch (ArrayIndexOutOfBoundsException e) {
			// TODO: handle exception
			System.out.println("Error: Invalid array index!");
		}catch (NullPointerException e) {
			// TODO: handle exception
			System.out.println("Error: Null value encountered!");
		}
	}
}
