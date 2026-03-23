import java.util.Scanner;

class DigitFrequencyAnalysisLevel3 {
    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Take input for a number
        System.out.print("Enter a number: ");
        long number = input.nextLong();

        if (number < 0) {
            number = -number;
        }

        // Find the count of digits in the number
        int count = 0;
        long temp = number;
        while (temp > 0) {
            count++;
            temp /= 10;
        }

        if (count == 0) {
            count = 1;
        }

        // Find the digits in the number and save them in an array
        int[] digits = new int[count];
        temp = number;
        for (int i = 0; i < digits.length; i++) {
            digits[i] = (int) (temp % 10);
            temp /= 10;
        }

        // Define a frequency array of size 10 and compute frequencies
        int[] frequency = new int[10];
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        // Display the frequency of each digit in the number
        System.out.println("\nDigit Frequency in " + number + ":");
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println("Frequency of digit " + i + " = " + frequency[i]);
            }
        }

        // Close the Scanner Object
        input.close();
    }
}