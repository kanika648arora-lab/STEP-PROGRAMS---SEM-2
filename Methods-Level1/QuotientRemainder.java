import java.util.Scanner;

class QuotientRemainderCalculator {

    public static int[] findRemainderAndQuotient(int number, int divisor) {

        int quotient = number / divisor;
        int remainder = number % divisor;

        return new int[]{remainder, quotient};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int number = sc.nextInt();

        System.out.print("Enter divisor: ");
        int divisor = sc.nextInt();

        if (divisor == 0) {
            System.out.println("Division by zero is not possible.");
        }
        else {

            int[] result = findRemainderAndQuotient(number, divisor);

            System.out.println("Remainder: " + result[0]);
            System.out.println("Quotient: " + result[1]);
        }

        sc.close();
    }
}