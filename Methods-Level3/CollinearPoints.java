import java.util.Scanner;

class CollinearPoints {

    public static boolean checkUsingSlope(
            double x1, double y1,
            double x2, double y2,
            double x3, double y3) {

        double slopeAB = (y2 - y1) / (x2 - x1);

        double slopeBC = (y3 - y2) / (x3 - x2);

        double slopeAC = (y3 - y1) / (x3 - x1);

        return Double.compare(slopeAB, slopeBC) == 0 &&
                Double.compare(slopeBC, slopeAC) == 0;
    }

    public static double findArea(
            double x1, double y1,
            double x2, double y2,
            double x3, double y3) {

        double area = 0.5 * Math.abs(
                x1 * (y2 - y3) +
                x2 * (y3 - y1) +
                x3 * (y1 - y2)
        );

        return area;
    }

    public static boolean checkUsingArea(
            double x1, double y1,
            double x2, double y2,
            double x3, double y3) {

        return findArea(x1, y1, x2, y2, x3, y3) == 0;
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

        System.out.print("Enter x3: ");
        double x3 = sc.nextDouble();

        System.out.print("Enter y3: ");
        double y3 = sc.nextDouble();

        double area = findArea(x1, y1, x2, y2, x3, y3);

        System.out.println("Area of Triangle: " + area);

        System.out.println("Using Area: " +
                (checkUsingArea(x1, y1, x2, y2, x3, y3)
                        ? "Collinear" : "Not Collinear"));

        if (x1 != x2 && x2 != x3 && x1 != x3) {

            System.out.println("Using Slope: " +
                    (checkUsingSlope(x1, y1, x2, y2, x3, y3)
                            ? "Collinear" : "Not Collinear"));
        }
        else {

            System.out.println("Slope method skipped because of vertical line or undefined slope.");
        }

        sc.close();
    }
}