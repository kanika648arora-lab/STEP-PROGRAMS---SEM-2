import java.util.Scanner;

class DigitFrequencyFinder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long number = input.nextLong();

        if (number < 0) {
            number = -number;
        }

        // Count digits
        int count = 0;
        long temp = number;
        while (temp > 0) {
            count++;
            temp /= 10;
        }

        if (count == 0) {
            count = 1; // For 0
        }

        // Extract digits
        int[] digits = new int[count];
        temp = number;
        for (int i = 0; i < count; i++) {
            digits[i] = (int) (temp % 10);
            temp /= 10;
        }

        // Calculate frequency array of size 10 (digits 0-9)
        int[] frequency = new int[10];
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        // Display frequencies
        System.out.println("\nDigit Frequency Table:");
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + ": " + frequency[i] + " time(s)");
            }
        }

        input.close();
    }
}