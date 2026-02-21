import java.util.Scanner;

class StudentGradeComputation2D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int totalStudents = input.nextInt();

        // 2D Array: cols -> 0: Physics, 1: Chemistry, 2: Maths
        double[][] marks = new double[totalStudents][3];
        double[] percentages = new double[totalStudents];
        char[] grades = new char[totalStudents];

        for (int i = 0; i < totalStudents; i++) {
            System.out.println("Student " + (i + 1) + ":");
            System.out.print("Physics: ");
            double p = input.nextDouble();
            System.out.print("Chemistry: ");
            double c = input.nextDouble();
            System.out.print("Maths: ");
            double m = input.nextDouble();

            if (p < 0 || c < 0 || m < 0) {
                System.out.println("Negative marks entered. Please enter again.");
                i--;
                continue;
            }

            marks[i][0] = p;
            marks[i][1] = c;
            marks[i][2] = m;

            percentages[i] = (p + c + m) / 3.0;

            if (percentages[i] >= 80) {
                grades[i] = 'A';
            } else if (percentages[i] >= 70) {
                grades[i] = 'B';
            } else if (percentages[i] >= 60) {
                grades[i] = 'C';
            } else if (percentages[i] >= 50) {
                grades[i] = 'D';
            } else if (percentages[i] >= 40) {
                grades[i] = 'E';
            } else {
                grades[i] = 'R';
            }
        }

        System.out.println("\nStudent\tPhysics\tChemistry\tMaths\tPercentage\tGrade");
        for (int i = 0; i < totalStudents; i++) {
            System.out.printf("%d\t%.1f\t%.1f\t\t%.1f\t%.2f%%\t\t%c\n", (i + 1), marks[i][0], marks[i][1], marks[i][2], percentages[i], grades[i]);
        }

        input.close();
    }
}