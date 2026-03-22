import java.util.Scanner;

class TeamBmiCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int totalPersons = input.nextInt();

        double[] weights = new double[totalPersons];
        double[] heights = new double[totalPersons];
        double[] bmis = new double[totalPersons];
        String[] statuses = new String[totalPersons];

        // Input
        for (int i = 0; i < totalPersons; i++) {
            System.out.println("Person " + (i + 1) + ":");
            System.out.print("Enter weight (kg): ");
            weights[i] = input.nextDouble();
            System.out.print("Enter height (meters): ");
            heights[i] = input.nextDouble();

            // Calculate BMI: weight / (height * height)
            bmis[i] = weights[i] / (heights[i] * heights[i]);

            // Determine status
            if (bmis[i] <= 18.4) {
                statuses[i] = "Underweight";
            } else if (bmis[i] <= 24.9) {
                statuses[i] = "Normal";
            } else if (bmis[i] <= 39.9) {
                statuses[i] = "Overweight";
            } else {
                statuses[i] = "Obese";
            }
        }

        // Display summary
        System.out.println("\nHeight (m)\tWeight (kg)\tBMI\t\tStatus");
        for (int i = 0; i < totalPersons; i++) {
            System.out.printf("%.2f\t\t%.2f\t\t%.2f\t\t%s\n", heights[i], weights[i], bmis[i], statuses[i]);
        }

        input.close();
    }
}