package OOPSConcept;

//Abstraction 
interface Payment{
	void pay(double amount);
}

//Implementation classes 
class CreditCardPayment implements Payment{

	@Override
	public void pay(double amount) {
		// TODO Auto-generated method stub
		System.out.println("Paid "+ amount +" Using CreditCardPayment" );
	}
	
}


class UPIPayment implements Payment{

	@Override
	public void pay(double amount) {
		// TODO Auto-generated method stub
		System.out.println("Paid "+ amount +" Using UPIPayment");
	}
	
}

class PayPal implements Payment{

	@Override
	public void pay(double amount) {
		// TODO Auto-generated method stub
		System.out.println("Paid "+ amount +" Using Paypal");
		
	}
	
}
public class AbstractionEx2 {
	public static void main(String[] args) {
		Payment p1=new CreditCardPayment();
		p1.pay(5000);
		
		
		Payment p2= new UPIPayment();
		p2.pay(3500);
		
		
		Payment p3 = new PayPal();
		p3.pay(4500);
	}

}
