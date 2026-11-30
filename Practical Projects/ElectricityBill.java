public class ElectricityBill {
    public static void main(String[] arrgs) {
        int units = 250;
        double totalBill = 0.0;

        if (units < 100) {
            totalBill = units * 2;
        } else if ( units <= 200) {
            totalBill = (100 * 2) + ((units - 100) * 3);
        } else {
            totalBill = (100 * 2) + (100 * 3) + ((units - 200) * 5);
        }

        System.out.println("Electricity Units: " + units);
        System.out.println("Total Electriciy Bill: " + totalBill);

        if (totalBill > 1000) {
            System.out.println("High Electricity Bill");
        } else {
            System.out.println("Normal Electriciy Bill");
        }
    }
}
