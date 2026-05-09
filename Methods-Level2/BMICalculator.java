import java.util.Scanner;

class BMICalculator {

    public static void calculateBMI(double[][] persons) {

        for (int i = 0; i < persons.length; i++) {

            double weight = persons[i][0];

            double height = persons[i][1] / 100;

            persons[i][2] = weight / (height * height);
        }
    }

    public static String[] findBMIStatus(double[][] persons) {

        String[] status = new String[persons.length];

        for (int i = 0; i < persons.length; i++) {

            double bmi = persons[i][2];

            if (bmi <= 18.4) {
                status[i] = "Underweight";
            }
            else if (bmi <= 24.9) {
                status[i] = "Normal";
            }
            else if (bmi <= 39.9) {
                status[i] = "Overweight";
            }
            else {
                status[i] = "Obese";
            }
        }

        return status;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[][] persons = new double[10][3];

        for (int i = 0; i < persons.length; i++) {

            System.out.println("\nPerson " + (i + 1));

            System.out.print("Enter weight in kg: ");
            persons[i][0] = sc.nextDouble();

            System.out.print("Enter height in cm: ");
            persons[i][1] = sc.nextDouble();
        }

        calculateBMI(persons);

        String[] status = findBMIStatus(persons);

        System.out.println("\nBMI DETAILS");

        for (int i = 0; i < persons.length; i++) {

            System.out.println("\nPerson " + (i + 1));

            System.out.println("Weight: " + persons[i][0] + " kg");

            System.out.println("Height: " + persons[i][1] + " cm");

            System.out.println("BMI: " + persons[i][2]);

            System.out.println("Status: " + status[i]);
        }

        sc.close();
    }
}