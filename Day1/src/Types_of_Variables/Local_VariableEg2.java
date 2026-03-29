//1. Local Variables

//Declared inside a method, constructor, or block.
//Created when the method is called and destroyed after method ends.
//Must be initialized before use.

package Types_of_Variables;

public class Local_VariableEg2 {
  
	public void display() {
		int number=100;
	    System.out.println("Local variable value: "+number);
	}
	
	public static void main(String[] args) {
		Local_VariableEg2 obj = new Local_VariableEg2();
		obj.display();
	}
}
