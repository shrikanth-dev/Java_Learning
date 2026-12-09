class Payment {

    void processPayment(double amount) {
        System.out.println("Processing general payment: ₹"+amount);
    }
}

class UpiPayment extends Payment {

    @Override 
    void processPayment(double amount) {
        System.out.println("Processing UPI payment: Rs"+amount);
    }
}

class CashOnDelivery extends  Payment {

    @Override 
    void processPayment(double amount) {
        System.out.println("Cash to be collectd on Delivery: Rs"+amount);
    }
}

class CardPayment extends Payment {

    @Override 
    void processPayment(double amount) {
        System.out.println("Processing card Payment: Rs"+amount);
    }
}


public class PaymentDemoMethodOverriding {
    public static void main(String[] args) {
        Payment payment;

        payment = new UpiPayment();
        payment.processPayment(500);

        payment = new CardPayment();
        payment.processPayment(600);

        payment = new CashOnDelivery();
        payment.processPayment(700);
    }
    
}
