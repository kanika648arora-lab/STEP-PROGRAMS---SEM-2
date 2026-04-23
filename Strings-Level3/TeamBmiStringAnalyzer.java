import java.util.Scanner;

public class TeamBmiStringAnalyzer {

    // Method to compute BMI and status for a single person
    public static String[] computeBmiAndStatus(double weightKg, double heightCm) {
        double heightM = heightCm / 100.0;
        double bmi = weightKg / (heightM * heightM);
        String status;

        if (bmi <= 18.4) {
            status = "Underweight";
        } else if (bmi <= 24.9) {
            status = "Normal";
        } else if (bmi <= 39.9) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        return new String[]{
            String.format("%.2f", heightCm),
            String.format("%.2f", weightKg),
            String.format("%.2f", bmi),
            status
        };
    }

    // Method to process the 2D array of weight and height into a 2D String summary array
    public static String[][] generateTeamBmiReport(double[][] personMetrics) {
        String[][] report = new String[personMetrics.length][4];
        for (int i = 0; i < personMetrics.length; i++) {
            double weight = personMetrics[i][0];
            double height = personMetrics[i][1];
            report[i] = computeBmiAndStatus(weight, height);
        }
        return report;
    }

    // Method to display the 2D String array in a tabular format
    public static void displayBmiTable(String[][] report) {
        System.out.println("\nHeight (cm)\tWeight (kg)\tBMI\t\tStatus");
        System.out.println("--------------------------------------------------------");
        for (String[] row : report) {
            System.out.println(row[0] + "\t\t" + row[1] + "\t\t" + row[2] + "\t\t" + row[3]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int teamSize = 10;
        double[][] personMetrics = new double[teamSize][2]; // [0] = weight (kg), [1] = height (cm)

        try {
            for (int i = 0; i < teamSize; i++) {
                System.out.println("Person " + (i + 1) + ":");
                System.out.print("Enter weight (kg): ");
                double weight = scanner.nextDouble();
                System.out.print("Enter height (cm): ");
                double height = scanner.nextDouble();

                if (weight <= 0 || height <= 0) {
                    System.out.println("Weight and height must be positive. Please re-enter.");
                    i--;
                    continue;
                }
                personMetrics[i][0] = weight;
                personMetrics[i][1] = height;
            }

            String[][] report = generateTeamBmiReport(personMetrics);
            displayBmiTable(report);
        } catch (Exception e) {
            System.err.println("Invalid input encountered: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}