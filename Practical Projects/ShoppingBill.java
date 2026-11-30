public class ShoppingBill {
    public static void main(String[] args) {
        double productPrice = 2500.0;
        int quantity = 3;

        double originalBill = productPrice * quantity;

        double discountPercetage;

        if (originalBill >= 10000) {
            discountPercetage = 20;
        } else if (originalBill >= 5000) {
            discountPercetage = 10;
        } else {
            discountPercetage = 0;
        }

        double discountAmount = originalBill * discountPercetage / 100;

        double finalBill = originalBill - discountAmount;

        System.out.println("Original Bill: " + originalBill);
        System.out.println("Discount: " + discountPercetage + "%");
        System.out.println("Discount Amount: " + discountAmount);
        System.out.println("Finl Bill: " + finalBill);

        if (finalBill > 6000) {
            System.out.println("High value purchase");
        } else {
            System.out.println("Regular purchase");
        }
    }
}
