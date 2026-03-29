package Interfaces;

interface Payment {
    void pay(double amount);
}

class CreditCardPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " Using Credit Card");
    }
}

class UPIPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " Using UPI");
    }
}

class PayPalPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " Using PayPal");
    }
}

public class PaymentGateway {
    public static void main(String[] args) {
        Payment payment;

        payment = new CreditCardPayment();
        payment.pay(2500);

        payment = new UPIPayment();
        payment.pay(3000);

        payment = new PayPalPayment();
        payment.pay(1400);
    }
}
