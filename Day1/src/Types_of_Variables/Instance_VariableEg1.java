package Types_of_Variables;

public class Instance_VariableEg1 {
	int age=18;
	String name="Naruto";  //Instance Variable 
	
	public static void main(String[]args) {
		Instance_VariableEg1 obj=new Instance_VariableEg1();
		
		//Accessing Instance variable through object Reference
		System.out.println("Age: "+obj.age);
		System.out.println("Name: "+obj.name);
		
	}

}
