import java.util.Scanner;

class NumberChecker3 {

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

    public static int findSum(int[] digits) {

        int sum = 0;

        for (int i = 0; i < digits.length; i++) {
            sum = sum + digits[i];
        }

        return sum;
    }

    public static double findSumOfSquares(int[] digits) {

        double sum = 0;

        for (int i = 0; i < digits.length; i++) {

            sum = sum + Math.pow(digits[i], 2);
        }

        return sum;
    }

    public static boolean isHarshadNumber(int number, int[] digits) {

        int sum = findSum(digits);

        if (sum == 0) {
            return false;
        }

        return number % sum == 0;
    }

    public static int[][] findFrequency(int[] digits) {

        int[][] frequency = new int[10][2];

        for (int i = 0; i < 10; i++) {

            frequency[i][0] = i;

            frequency[i][1] = 0;
        }

        for (int i = 0; i < digits.length; i++) {

            frequency[digits[i]][1]++;
        }

        return frequency;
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

            System.out.println("Sum of Digits: " + findSum(digits));

            System.out.println("Sum of Squares: " +
                    findSumOfSquares(digits));

            System.out.println("Harshad Number: " +
                    isHarshadNumber(number, digits));

            int[][] frequency = findFrequency(digits);

            System.out.println("\nDigit Frequency:");

            System.out.println("Digit\tFrequency");

            for (int i = 0; i < 10; i++) {

                if (frequency[i][1] > 0) {

                    System.out.println(frequency[i][0] + "\t" +
                            frequency[i][1]);
                }
            }
        }

        sc.close();
    }
}