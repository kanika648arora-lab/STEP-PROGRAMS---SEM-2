import java.util.Scanner;

class NaturalNumberSum {

    public static int findSumUsingRecursion(int number) {

        if (number == 0) {
            return 0;
        }

        return number + findSumUsingRecursion(number - 1);
    }

    public static int findSumUsingFormula(int number) {

        int sum = number * (number + 1) / 2;

        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number < 0) {
            System.out.println("Enter a natural number.");
        }
        else {

            int recursiveSum = findSumUsingRecursion(number);

            int formulaSum = findSumUsingFormula(number);

            System.out.println("Sum using Recursion: " + recursiveSum);

            System.out.println("Sum using Formula: " + formulaSum);

            if (recursiveSum == formulaSum) {
                System.out.println("Both results are correct.");
            }
            else {
                System.out.println("Results are different.");
            }
        }

        sc.close();
    }
}