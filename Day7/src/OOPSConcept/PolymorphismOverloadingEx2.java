package OOPSConcept;
class Display{
	void m1(String msg) {
		System.out.println("Message: "+msg);
	}
	
	void m1(String msg, int times) {
		for(int i=0; i<times; i++) {
			System.out.println("Message: "+msg);
		}
	}
}
public class PolymorphismOverloadingEx2 {

	public static void main(String[] args) {
		Display d= new Display();
		d.m1("Hello");               // Calls single-argument method
		d.m1("Hi", 3);               // Calls two-argument method
	}
}
