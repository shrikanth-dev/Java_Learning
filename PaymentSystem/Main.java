package PaymentSystem;

public class Main {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();

        Payment upi = new UpiPament();
        Payment creditCard = new CreditCardPayment();
        Payment netBanking = new NetBankingPayment();

        processor.executePayment(upi, 50050);
        processor.executePayment(creditCard, 60000);
        processor.executePayment(netBanking, 15000);

    }
}
