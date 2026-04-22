import java.util.Scanner;

class NumberChecker2 {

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

    public static boolean isDuckNumber(int[] digits) {

        for (int i = 0; i < digits.length; i++) {

            if (digits[i] == 0) {
                return true;
            }
        }

        return false;
    }

    public static boolean isArmstrongNumber(int number, int[] digits) {

        int sum = 0;

        int power = digits.length;

        for (int i = 0; i < digits.length; i++) {

            sum = sum + (int)Math.pow(digits[i], power);
        }

        return sum == number;
    }

    public static int[] findLargest(int[] digits) {

        int largest = Integer.MIN_VALUE;

        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < digits.length; i++) {

            if (digits[i] > largest) {

                secondLargest = largest;

                largest = digits[i];
            }
            else if (digits[i] > secondLargest && digits[i] != largest) {

                secondLargest = digits[i];
            }
        }

        return new int[]{largest, secondLargest};
    }

    public static int[] findSmallest(int[] digits) {

        int smallest = Integer.MAX_VALUE;

        int secondSmallest = Integer.MAX_VALUE;

        for (int i = 0; i < digits.length; i++) {

            if (digits[i] < smallest) {

                secondSmallest = smallest;

                smallest = digits[i];
            }
            else if (digits[i] < secondSmallest && digits[i] != smallest) {

                secondSmallest = digits[i];
            }
        }

        return new int[]{smallest, secondSmallest};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");

        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Enter a positive number.");
        }
        else {

            int count = countDigits(number);

            int[] digits = getDigits(number);

            System.out.println("Number of Digits: " + count);

            System.out.print("Digits: ");

            for (int i = 0; i < digits.length; i++) {
                System.out.print(digits[i] + " ");
            }

            System.out.println();

            System.out.println("Duck Number: " + isDuckNumber(digits));

            System.out.println("Armstrong Number: " +
                    isArmstrongNumber(number, digits));

            int[] largest = findLargest(digits);

            System.out.println("Largest Digit: " + largest[0]);

            if (largest[1] != Integer.MIN_VALUE) {
                System.out.println("Second Largest Digit: " + largest[1]);
            }
            else {
                System.out.println("No Second Largest Distinct Digit");
            }

            int[] smallest = findSmallest(digits);

            System.out.println("Smallest Digit: " + smallest[0]);

            if (smallest[1] != Integer.MAX_VALUE) {
                System.out.println("Second Smallest Digit: " + smallest[1]);
            }
            else {
                System.out.println("No Second Smallest Distinct Digit");
            }
        }

        sc.close();
    }
}