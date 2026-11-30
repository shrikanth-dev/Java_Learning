public class StudentResult {
    public static void main(String[] args) {

        int[] marks = {
            48, 
            89,
            56,
            65,
            36
        };

        int total = 0;
        boolean hasPassed = true;

        for (int i = 0; i < marks.length; i++) {
            total += marks[i];

            if (marks[i] < 35) {
                hasPassed = false;
            }

        }

        double average = (double) total / marks.length;

        System.out.println("Average: " + average);
        System.out.println("Total Marks: " + total);

        if (hasPassed) {
            System.out.println("Result: student passed");
        } else {
            System.out.println("Result: Student failed");
        }

        System.out.println("\n===== EVEN NUMBERS =====");

        for (int i = 1; i <= 50; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " ");
            }
        }

        System.out.println("\n\n===== FACTORIAL =====");
        int number = 5;
        long factorial = 1;

        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }
        System.out.println("Factorial of" + number + ": "+ factorial);

        System.out.println("\n===== NUMBER PATTERN =====");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
