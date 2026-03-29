package Types_of_Operators;

public class InstanceOfOperator {
	
	public static void main(String[]args) {
		String name="Naruto";
		//following will return true since name is a type of String
		boolean result= name instanceof String;
		System.out.println(result);
	}

}
