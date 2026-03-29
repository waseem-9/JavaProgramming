package Types_of_Variables;

public class Instance_VariableEg2 {
	int age=19;
	String name="Sasuke";   //Instance Variable
	
	//Method to display age
	public void age() {
		System.out.println("Age: "+age);
	}
	
	//Method to display name
	public void name() {
		System.out.println("Name: "+name);
	}
	
	public static void main(String[]args) {
		Instance_VariableEg2 obj= new Instance_VariableEg2();
		obj.age();   //Calling Method
		obj.name();  //Calling Method
	}
	

}
