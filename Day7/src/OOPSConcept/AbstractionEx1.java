package OOPSConcept;

abstract class Vehicle{        //abstract class
	abstract void start();    //Abstract Method
	
	void fuel() {
		System.out.println("fueling the Vehicle...");
	}
}
	class Car extends Vehicle{

		@Override
		void start() {
			// TODO Auto-generated method stub
			System.out.println("Car Starts With a Key");
			
		}
		
	}
	
	class Bike extends Vehicle{

		@Override
		void start() {
			// TODO Auto-generated method stub
			System.out.println("Bike Starts With a Kick");
		}
		
	}
public class AbstractionEx1 {
	public static void main(String[] args) {
		Vehicle v1 = new Car();
		v1.start();
		v1.fuel();
		
		
		
		Vehicle v2 = new Bike();
		v2.start();
	}

}
