import java.util.Scanner;

class AthleteTriangularParkRun {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter side 1 in meters: ");
        double side1 = input.nextDouble();

        System.out.print("Enter side 2 in meters: ");
        double side2 = input.nextDouble();

        System.out.print("Enter side 3 in meters: ");
        double side3 = input.nextDouble();

        double perimeter = side1 + side2 + side3;
        double targetDistanceMeters = 5000.0; // 5 km = 5000 m
        double numberOfRounds = targetDistanceMeters / perimeter;

        System.out.println("The total number of rounds the athlete will run is " + 
                           numberOfRounds + " to complete 5 km.");
        input.close();
    }
}