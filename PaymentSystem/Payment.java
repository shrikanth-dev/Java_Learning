package PaymentSystem;

public interface Payment {
    void processPayment(double amount);

    default void printReceipt() {
        System.out.println("Payment receipt is generated successfully.");
    }
}