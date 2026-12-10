
class Payment {
    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    void processPayment() {
        System.out.println("Processing payment");
    }

    void displaypaymentStatus() {
        System.out.println("Pyment is successful");
    }
}

class UpiPayment extends Payment {

    UpiPayment(double amount) {
        super(amount);
    }

    @Override 
    void processPayment() {
        System.out.println("Processing payment of UPI: Rs"+amount);

        super.displaypaymentStatus();
    }

    
}

class CardPayment extends Payment {
    CardPayment(double amount) {
        super(amount);
    }

    @Override 
    void processPayment() {
        System.out.println("Processing payment of Catd Payment: Rs"+amount);

        super.displaypaymentStatus();
    }

}

class CashOnDelivery extends Payment {
    CashOnDelivery(double amount) {
        super(amount);
    }

    @Override 
    void processPayment() {
        System.out.println("Processing payment of cash on Delivery: Rs"+amount);
        super.displaypaymentStatus();
    }

}


public class PaymentManagement {
    public static void main(String[] args) {
        Payment payment;

        payment = new UpiPayment(4000.0);
        payment.processPayment();

        payment = new CardPayment(55.0);
        payment.processPayment();

        payment = new CashOnDelivery(133456.7);
        payment.processPayment();

        
    }
}
