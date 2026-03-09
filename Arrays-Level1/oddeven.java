import java.util.Scanner;

class OddEvenArraySegregator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive natural number: ");
        int number = input.nextInt();

        // Validate natural number
        if (number <= 0) {
            System.err.println("Invalid input. Must be a natural number (> 0).");
            System.exit(0);
        }

        // Allocate array sizes
        int arrayCapacity = (number / 2) + 1;
        int[] evenNumbers = new int[arrayCapacity];
        int[] oddNumbers = new int[arrayCapacity];

        int evenIndex = 0;
        int oddIndex = 0;

        // Classify numbers from 1 to number
        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) {
                evenNumbers[evenIndex] = i;
                evenIndex++;
            } else {
                oddNumbers[oddIndex] = i;
                oddIndex++;
            }
        }

        // Print odd numbers
        System.out.print("Odd numbers array: ");
        for (int i = 0; i < oddIndex; i++) {
            System.out.print(oddNumbers[i] + " ");
        }
        System.out.println();

        // Print even numbers
        System.out.print("Even numbers array: ");
        for (int i = 0; i < evenIndex; i++) {
            System.out.print(evenNumbers[i] + " ");
        }
        System.out.println();

        input.close();
    }
}