import java.util.Scanner;

class NumberPropertyChecker {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Define array of 5 elements
        int totalNumbers = 5;
        int[] numbers = new int[totalNumbers];

        // Take user input
        System.out.println("Enter " + numbers.length + " numbers:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // Loop through the array and check properties
        for (int i = 0; i < numbers.length; i++) {
            int currentNum = numbers[i];
            if (currentNum > 0) {
                if (currentNum % 2 == 0) {
                    System.out.println(currentNum + " is positive and even");
                } else {
                    System.out.println(currentNum + " is positive and odd");
                }
            } else if (currentNum < 0) {
                System.out.println(currentNum + " is negative");
            } else {
                System.out.println(currentNum + " is zero");
            }
        }

        // Compare first and last elements
        int firstElement = numbers[0];
        int lastElement = numbers[numbers.length - 1];

        if (firstElement == lastElement) {
            System.out.println("The first element (" + firstElement + ") and last element (" + lastElement + ") are equal.");
        } else if (firstElement > lastElement) {
            System.out.println("The first element (" + firstElement + ") is greater than the last element (" + lastElement + ").");
        } else {
            System.out.println("The first element (" + firstElement + ") is less than the last element (" + lastElement + ").");
        }

        input.close();
    }
}