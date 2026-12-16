package PaymentSystem;

public class CreditCardPayment implements Payment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing payment of "+amount);
    }
}
