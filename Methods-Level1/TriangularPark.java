import java.util.Scanner;

class TriangularPark {

    public static double calculateRounds(double side1, double side2, double side3) {

        double perimeter = side1 + side2 + side3;

        double distance = 5000;

        double rounds = distance / perimeter;

        return rounds;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first side: ");
        double side1 = sc.nextDouble();

        System.out.print("Enter second side: ");
        double side2 = sc.nextDouble();

        System.out.print("Enter third side: ");
        double side3 = sc.nextDouble();

        double rounds = calculateRounds(side1, side2, side3);

        System.out.println("Number of rounds required: " + rounds);

        sc.close();
    }
}