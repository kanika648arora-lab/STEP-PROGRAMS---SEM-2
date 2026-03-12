import java.util.Scanner;

class MultiplicationTableRange {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        int startMultiplier = 6;
        int endMultiplier = 9;
        int rangeSize = endMultiplier - startMultiplier + 1;
        int[] multiplicationResult = new int[rangeSize];

        // Populate table from 6 to 9
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = startMultiplier + i;
            multiplicationResult[i] = number * multiplier;
        }

        // Display the results
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = startMultiplier + i;
            System.out.println(number + " * " + multiplier + " = " + multiplicationResult[i]);
        }

        input.close();
    }
}