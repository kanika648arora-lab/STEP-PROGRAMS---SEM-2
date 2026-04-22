import java.util.Scanner;

class EuclideanDistance {

    public static double findDistance(
            double x1, double y1,
            double x2, double y2) {

        double distance = Math.sqrt(
                Math.pow(x2 - x1, 2) +
                Math.pow(y2 - y1, 2)
        );

        return distance;
    }

    public static double[] findLineEquation(
            double x1, double y1,
            double x2, double y2) {

        double slope = (y2 - y1) / (x2 - x1);

        double intercept = y1 - slope * x1;

        return new double[]{slope, intercept};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x1: ");
        double x1 = sc.nextDouble();

        System.out.print("Enter y1: ");
        double y1 = sc.nextDouble();

        System.out.print("Enter x2: ");
        double x2 = sc.nextDouble();

        System.out.print("Enter y2: ");
        double y2 = sc.nextDouble();

        double distance = findDistance(x1, y1, x2, y2);

        System.out.println("Euclidean Distance: " + distance);

        if (x1 == x2) {

            System.out.println("Equation of Line: x = " + x1);
        }
        else {

            double[] equation = findLineEquation(x1, y1, x2, y2);

            System.out.println("Slope: " + equation[0]);

            System.out.println("Y-Intercept: " + equation[1]);

            System.out.println("Equation: y = " +
                    equation[0] + "x + " + equation[1]);
        }

        sc.close();
    }
}