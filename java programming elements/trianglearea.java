import java.util.Scanner;

class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base in cm: ");
        double baseCm = input.nextDouble();

        System.out.print("Enter height in cm: ");
        double heightCm = input.nextDouble();

        double areaSqCm = 0.5 * baseCm * heightCm;
        double cmToInches = 2.54;
        double baseInches = baseCm / cmToInches;
        double heightInches = heightCm / cmToInches;
        double areaSqInches = 0.5 * baseInches * heightInches;

        System.out.println("The Area of the triangle in sq in is " + areaSqInches + 
                           " and sq cm is " + areaSqCm);
        input.close();
    }
}