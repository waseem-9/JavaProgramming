package ExceptionHandling;

public class NullPointerExceptionEx3 {

	public static void main(String [] args) {
		try {
			String name=null;
			System.out.println(name.length());
		} catch (NullPointerException e) {
			// TODO: handle exception
			System.out.println("Error: Null value encountered!");
		}
	}
}
