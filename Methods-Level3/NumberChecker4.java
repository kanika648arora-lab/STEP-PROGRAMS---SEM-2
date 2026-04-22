import java.util.Scanner;

class NumberChecker4 {

    public static int countDigits(int number) {

        int count = 0;

        while (number > 0) {
            count++;
            number = number / 10;
        }

        return count;
    }

    public static int[] getDigits(int number) {

        int count = countDigits(number);

        int[] digits = new int[count];

        for (int i = count - 1; i >= 0; i--) {

            digits[i] = number % 10;

            number = number / 10;
        }

        return digits;
    }

    public static int[] reverseArray(int[] digits) {

        int[] reverse = new int[digits.length];

        for (int i = 0; i < digits.length; i++) {

            reverse[i] = digits[digits.length - 1 - i];
        }

        return reverse;
    }

    public static boolean compareArrays(int[] array1, int[] array2) {

        if (array1.length != array2.length) {
            return false;
        }

        for (int i = 0; i < array1.length; i++) {

            if (array1[i] != array2[i]) {
                return false;
            }
        }

        return true;
    }

    public static boolean isPalindrome(int[] digits) {

        int[] reverse = reverseArray(digits);

        return compareArrays(digits, reverse);
    }

    public static boolean isDuckNumber(int[] digits) {

        for (int i = 0; i < digits.length; i++) {

            if (digits[i] == 0) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");

        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Enter a positive number.");
        }
        else {

            int[] digits = getDigits(number);

            int[] reverse = reverseArray(digits);

            System.out.print("Original Array: ");

            for (int i = 0; i < digits.length; i++) {
                System.out.print(digits[i] + " ");
            }

            System.out.print("\nReversed Array: ");

            for (int i = 0; i < reverse.length; i++) {
                System.out.print(reverse[i] + " ");
            }

            System.out.println("\nPalindrome Number: " +
                    isPalindrome(digits));

            System.out.println("Duck Number: " +
                    isDuckNumber(digits));
        }

        sc.close();
    }
}