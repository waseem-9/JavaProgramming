package OOPSConcept;

class Animal{
	void sound() {
		System.out.println("Animal Makes Sound");      
	}
}

class Dog extends Animal{
	@Override
	void sound() {            // Overriding the parent method
		System.out.println("Dog Barks");
	}
}


public class polyOverridingEx1 {
	public static void main(String[] args) {
        Animal a = new Animal();
        a.sound();   // Output: Animal makes a sound

        Animal d = new Dog(); // Parent reference, Child object
        d.sound();   // Output: Dog barks (Overridden method runs)
    }
}
