package PaymentSystem;

public class UpiPament implements Payment {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing Payment of "+amount);
    }
}
