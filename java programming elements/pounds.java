import java.util.Scanner;

class PoundsToKg {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double weightInPounds = input.nextDouble();

        // 1 pound = 2.2 kg as specified in document hint
        double conversionFactor = 2.2;
        double weightInKg = weightInPounds * conversionFactor;

        System.out.println("The weight of the person in pounds is " + weightInPounds + 
                           " and in kg is " + weightInKg);
        input.close();
    }
}