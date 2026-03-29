package DeclarationAndAccessModifier;

//Example2:-Payment System using abstract class.
//Abstract class (blueprint)
abstract class Payment {
 // Abstract method → must be implemented by all payment types
 abstract void pay(double amount);

 // Concrete method → common for all payments
 void receipt(double amount) {
     System.out.println("Payment of ₹" + amount + " successful. Receipt generated.\n");
 }
}

//Subclass for Credit Card Payment
class CreditCardPayment extends Payment {
 @Override
 void pay(double amount) {
     System.out.println("Paid ₹" + amount + " using Credit Card.");
 }
}

//Subclass for UPI Payment
class UpiPayment extends Payment {
 @Override
 void pay(double amount) {
     System.out.println("Paid ₹" + amount + " using UPI.");
 }
}

//Subclass for PayPal Payment
class PayPalPayment extends Payment {
 @Override
 void pay(double amount) {
     System.out.println("Paid ₹" + amount + " using PayPal.");
 }
}


//Main class to test the program
public class AbstractMethodEx2 {
	public static void main(String[] args) {
		 // Credit Card Payment
        Payment p1 = new CreditCardPayment();
        p1.pay(500);
        p1.receipt(500);

        // UPI Payment
        Payment p2 = new UpiPayment();
        p2.pay(1000);
        p2.receipt(1000);

        // PayPal Payment
        Payment p3 = new PayPalPayment();
        p3.pay(750);
        p3.receipt(750);
		
	}

}
