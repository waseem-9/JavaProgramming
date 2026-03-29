package OOPSConcept;

class Bank{
	private String AccHolder;
	private String AccNumber;
	private double balance;
	
	//Constructor Using Fields
	public Bank(String accHolder, String string, double balance) {
		super();
		AccHolder = accHolder;
		AccNumber = string;
		this.balance = balance;
	}

	public String getAccHolder() {
		return AccHolder;
	}

	
	public String getAccNumber() {
		return AccNumber;
	}


	public double getBalance() {
		return balance;
	}

	//Set For Account Holder
	public void setAccHolder(String accHolder) {
		AccHolder = accHolder;
	}

	//Business Logic Methods 
	public void deposit(double amount) {
		if(amount>0) {
			balance+=amount;
			System.out.println("Deposited: "+amount);
		}else {
			System.out.println("Invalid Deposite amount!");
		}
	}
	
	
	//Withdraw amount 
	public void withdraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance-=amount;
			System.out.println("Withdrawn: "+amount);
		}else {
			System.out.println("Insufficient Balance or Invalid Amount");
		}
	}
}
public class EncapsulationEx2 {

	public static void main(String[] args) {
		Bank acc = new Bank("Rahul", "Ab1679", 5000);
		
		
		System.out.println("Account Holder: "+acc.getAccHolder());
		System.out.println("Account Number: "+acc.getAccNumber());
		System.out.println("Balance: "+acc.getBalance());
		
		
		acc.deposit(3000);
		acc.withdraw(4000);
		
		
		System.out.println("Final Balance: "+acc.getBalance());
		
	}
}
