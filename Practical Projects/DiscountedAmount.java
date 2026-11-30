public class DiscountedAmount{
    public static void main(String[] args) {
        double price = 2000.0;
        double discountPercentage = 15.0;

        double discountAmount = price * discountPercentage / 100;

        double finalPrice = price - discountAmount;

        System.out.println("Original Price: " + price);
        System.out.println("Discount: " + discountAmount);
        System.out.println("Final Price: " + finalPrice);
    }
}