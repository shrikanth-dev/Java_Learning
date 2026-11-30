public class ArrayOpertions {
    public static void main(String[] args) {
        int [] numbers;

        numbers = new int[] {23,45,6,2,7,6,23,32,56,3};

        int maximum = numbers[0];
        int minimum = numbers[0];
        int sum = 0;

        for (int number: numbers) {
            if (number % 2 == 0) {
                System.out.print(number + " ");
            }

            sum += number;

            if (number > maximum) {
                maximum = number;
            }

            if (number < minimum) {
                minimum = number;
            }
        }

        System.out.println("Sum: "+ sum);
        System.out.println("Maximum: "+ maximum);
        System.out.println("Minimum: "+ minimum);

        int searchNumber = 45;
        boolean found = false;

        for (int number: numbers) {
            if (number == searchNumber) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println(searchNumber+" Exists in array");
        } else {
            System.out.println(searchNumber+" doesn't exists in array");
        }
    }
}