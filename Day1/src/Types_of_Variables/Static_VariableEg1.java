package Types_of_Variables;

public class Static_VariableEg1 {

	//Static Variable (Shared by all objects)
	static String college ="Leaf Village Academy";
	
	//Instance Variable
	String name;
	int age;
	
	
	public void display() {
		System.out.println("Name: "+name+ ", Age: "+age+ ", College: "+college);
	}
	 
	public static void main(String[] args) {
		//Object 1
		Static_VariableEg1 S1 = new Static_VariableEg1();
		S1.age=18;
		S1.name="Naruto";
		S1.display();
		
		
		//Object 2
		Static_VariableEg1 S2 = new Static_VariableEg1();
		S2.age=19;
		S2.name="Susuke";
		S2.display();
		
		
	}
	
}
