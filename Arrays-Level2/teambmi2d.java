import java.util.Scanner;

class TeamBmi2DArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int number = input.nextInt();

        // 2D Array: [0] = height, [1] = weight, [2] = BMI
        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        for (int i = 0; i < number; i++) {
            System.out.println("Person " + (i + 1) + ":");
            System.out.print("Enter height (meters): ");
            double height = input.nextDouble();
            System.out.print("Enter weight (kg): ");
            double weight = input.nextDouble();

            if (height <= 0 || weight <= 0) {
                System.out.println("Invalid input. Values must be positive. Re-enter.");
                i--;
                continue;
            }

            personData[i][0] = height;
            personData[i][1] = weight;
            personData[i][2] = weight / (height * height);

            double bmi = personData[i][2];
            if (bmi <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (bmi <= 24.9) {
                weightStatus[i] = "Normal";
            } else if (bmi <= 39.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        System.out.println("\nHeight (m)\tWeight (kg)\tBMI\t\tStatus");
        for (int i = 0; i < number; i++) {
            System.out.printf("%.2f\t\t%.2f\t\t%.2f\t\t%s\n", personData[i][0], personData[i][1], personData[i][2], weightStatus[i]);
        }

        input.close();
    }
}