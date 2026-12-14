abstract class Payment {
    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    void displayAmount() {
        System.out.println("Payment Amount: "+amount);
    }

    abstract void processPayment();
}

class UpiPayment extends Payment {
    UpiPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("Processing UPI payment...");
        System.out.println("UPI payment completed successfully");
    }
}

class CardPayment extends Payment {
    CardPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("Processing card payment...");
        System.out.println("Card payment completed successfully");
    }
}



public class EcommercePaymentDemoAbstraction {
    public static void main(String[] args) {
        Payment payment;

        payment = new UpiPayment(2500);

        payment.displayAmount();
        payment.processPayment();

        System.out.println();

        payment = new CardPayment(2500);

        payment.displayAmount();
        payment.processPayment();
    }
}
