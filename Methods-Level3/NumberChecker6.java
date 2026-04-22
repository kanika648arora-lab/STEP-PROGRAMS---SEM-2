import java.util.Scanner;

class NumberChecker6 {

    public static int findSumOfDivisors(int number) {

        int sum = 0;

        for (int i = 1; i < number; i++) {

            if (number % i == 0) {
                sum = sum + i;
            }
        }

        return sum;
    }

    public static boolean isPerfect(int number) {

        return number > 0 && findSumOfDivisors(number) == number;
    }

    public static boolean isAbundant(int number) {

        return number > 0 && findSumOfDivisors(number) > number;
    }

    public static boolean isDeficient(int number) {

        return number > 0 && findSumOfDivisors(number) < number;
    }

    public static int factorial(int number) {

        int factorial = 1;

        for (int i = 1; i <= number; i++) {
            factorial = factorial * i;
        }

        return factorial;
    }

    public static boolean isStrong(int number) {

        int temp = number;

        int sum = 0;

        while (temp > 0) {

            int digit = temp % 10;

            sum = sum + factorial(digit);

            temp = temp / 10;
        }

        return sum == number;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");

        int number = sc.nextInt();

        System.out.println("Perfect Number: " + isPerfect(number));

        System.out.println("Abundant Number: " + isAbundant(number));

        System.out.println("Deficient Number: " + isDeficient(number));

        System.out.println("Strong Number: " + isStrong(number));

        sc.close();
    }
}