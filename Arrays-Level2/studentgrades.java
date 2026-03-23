import java.util.Scanner;

class StudentGradeComputation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int totalStudents = input.nextInt();

        double[] physicsMarks = new double[totalStudents];
        double[] chemistryMarks = new double[totalStudents];
        double[] mathsMarks = new double[totalStudents];
        double[] percentages = new double[totalStudents];
        char[] grades = new char[totalStudents];

        for (int i = 0; i < totalStudents; i++) {
            System.out.println("Student " + (i + 1) + ":");
            System.out.print("Enter Physics marks: ");
            double p = input.nextDouble();
            System.out.print("Enter Chemistry marks: ");
            double c = input.nextDouble();
            System.out.print("Enter Maths marks: ");
            double m = input.nextDouble();

            if (p < 0 || c < 0 || m < 0) {
                System.out.println("Marks cannot be negative. Re-enter for this student.");
                i--;
                continue;
            }

            physicsMarks[i] = p;
            chemistryMarks[i] = c;
            mathsMarks[i] = m;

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
            System.out.printf("%d\t%.1f\t%.1f\t\t%.1f\t%.2f%%\t\t%c\n", (i + 1), physicsMarks[i], chemistryMarks[i], mathsMarks[i], percentages[i], grades[i]);
        }

        input.close();
    }
}