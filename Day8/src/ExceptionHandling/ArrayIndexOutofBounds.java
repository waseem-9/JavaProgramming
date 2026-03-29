package ExceptionHandling;

public class ArrayIndexOutofBounds {

	public static void main(String[] args) {
		try {
			int arr[]= {10, 20, 30, 40, 50};
			System.out.println(arr[5]);
		} catch (ArrayIndexOutOfBoundsException e) {
			// TODO: handle exception
			System.out.println("Error: Invalid array index!");
		}
	}
}
