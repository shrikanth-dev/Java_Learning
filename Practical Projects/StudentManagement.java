public class StudentManagement {
    static int studentCount = 0;
    String studentName;

    StudentManagement(String studentName) {
        this.studentName = studentName;
        studentCount++;
    }

    public static int calculateTotal(int[] marks) {
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    public static double calculateAverage(int total, int numberOfSubjects) {
        if (numberOfSubjects == 0) {
            return 0;
        }

        return (double) total / numberOfSubjects;
    }

    public static boolean isPassed(int[] marks) {
        for (int mark : marks) {
            if (mark < 35) {
                return false;
            }
        }
        return true;
    }

    public static void displayResult(
            String name,
            int total,
            double average,
            boolean passed) {
        System.out.println("\n=== STUDENT RESULT====");
        System.out.println("Student Name: " + name);
        System.out.println("Total Marks:" + total);
        System.out.println("Average Marks: " + average);
        System.out.println("Passed " + (passed ? "PASS" : "FAIL"));
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static long calculateFactorial(int number) {
        if (number < 0) {
            throw new IllegalArgumentException(
                    "Factorial is not defined for negative numbers");
        }

        long factorial = 1;
        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }
        return factorial;
    }

    public static void main(String[] args) {
        StudentManagement student1 = new StudentManagement("Rahul");
        StudentManagement student2 = new StudentManagement("Arun");

        int[] marks = { 85, 34, 56, 57, 76 };

        int total = calculateTotal(marks);
        double average = calculateAverage(total, marks.length);
        boolean passed = isPassed(marks);

        displayResult(student1.studentName, total, average, passed);

        // Demonstrate overloaded methods
        System.out.println("\n===== METHOD OVERLOADING =====");
        System.out.println("Add two integers: " + add(10, 20));
        System.out.println("Add three integers: " + add(10, 20, 30));
        System.out.println("Add two doubles: " + add(10.5, 20.5));

        // Demonstrate factorial
        System.out.println("\n===== FACTORIAL =====");
        System.out.println("Factorial of 5: " + calculateFactorial(5));

        // Demonstrate static variable
        System.out.println("\n===== STUDENT COUNT =====");
        System.out.println("Total students created: " + studentCount);
    }
}