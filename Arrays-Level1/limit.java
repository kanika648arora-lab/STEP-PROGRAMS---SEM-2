import java.util.Scanner;

class StoreNumbersUntilLimit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Define array of size 10 and tracking variables
        int maxCapacity = 10;
        double[] numbers = new double[maxCapacity];
        double totalSum = 0.0;
        int index = 0;

        // Take inputs until negative, zero, or array limit is reached
        System.out.println("Enter up to 10 positive numbers (enter 0 or negative to stop):");
        while (true) {
            if (index == numbers.length) {
                break;
            }

            System.out.print("Enter value: ");
            double userEntry = input.nextDouble();

            if (userEntry <= 0) {
                break;
            }

            numbers[index] = userEntry;
            index++;
        }

        // Display entered numbers and compute sum
        System.out.println("\nNumbers entered:");
        for (int i = 0; i < index; i++) {
            System.out.println("Element " + (i + 1) + ": " + numbers[i]);
            totalSum += numbers[i];
        }

        // Display total
        System.out.println("Sum of numbers: " + totalSum);

        input.close();
    }
}