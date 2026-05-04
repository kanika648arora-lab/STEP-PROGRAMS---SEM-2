import java.util.Scanner;

class ChocolateDistributionApp {

    public static int[] findRemainderAndQuotient(int number, int divisor) {

        int chocolatesPerChild = number / divisor;
        int remainingChocolates = number % divisor;

        return new int[]{chocolatesPerChild, remainingChocolates};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of chocolates: ");
        int numberOfChocolates = sc.nextInt();

        System.out.print("Enter number of children: ");
        int numberOfChildren = sc.nextInt();

        if (numberOfChildren <= 0) {
            System.out.println("Number of children must be positive.");
        }
        else {

            int[] result = findRemainderAndQuotient(
                    numberOfChocolates, numberOfChildren);

            System.out.println("Chocolates each child gets: " + result[0]);

            System.out.println("Remaining chocolates: " + result[1]);
        }

        sc.close();
    }
}