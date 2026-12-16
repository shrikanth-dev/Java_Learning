package PaymentSystem;

public class PaymentProcessor {
    public void executePayment(Payment payment, double amount) {
        payment.processPayment(amount);
        payment.printReceipt();
    }
}
