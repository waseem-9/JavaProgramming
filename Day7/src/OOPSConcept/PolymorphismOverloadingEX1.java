package OOPSConcept;

class Calculator {
    // Method Overloading
    public int add(int a, int b) {
        return a + b;
    }
    public double add(double a, double b) {
        return a + b;
    }
}
public class PolymorphismOverloadingEX1 {
	public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println(c.add(5, 10));      // calls int version
        System.out.println(c.add(5.5, 2.5));  // calls double version
    }
}
