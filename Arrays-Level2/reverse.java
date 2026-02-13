import java.util.Scanner;

class ReverseNumberUsingArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number < 0) {
            System.err.println("Invalid Number. Please enter a positive integer.");
            System.exit(0);
        }

        // Count digits
        int count = 0;
        int temp = number;
        while (temp > 0) {
            count++;
            temp /= 10;
        }

        // Extract digits
        int[] digits = new int[count];
        temp = number;
        for (int i = 0; i < count; i++) {
            digits[i] = temp % 10;
            temp /= 10;
        }

        // Store into reverse array
        int[] reversed = new int[count];
        for (int i = 0; i < count; i++) {
            reversed[i] = digits[count - 1 - i];
        }

        // Display reverse order
        System.out.print("Reversed digits: ");
        for (int i = 0; i < reversed.length; i++) {
            System.out.print(digits[i] + " ");
        }
        System.out.println();

        input.close();
    }
}