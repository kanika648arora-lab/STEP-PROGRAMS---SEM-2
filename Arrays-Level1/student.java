import java.util.Scanner;

class StudentVotingEligibility {
    public static void main(String[] args) {
        // Create Scanner object for standard keyboard input
        Scanner input = new Scanner(System.in);

        // Define integer array of 10 elements to store ages of 10 students
        int totalStudents = 10;
        int[] studentAges = new int[totalStudents];

        // Prompt and take input for student ages
        System.out.println("Enter the age of " + studentAges.length + " students:");
        for (int i = 0; i < studentAges.length; i++) {
            System.out.print("Student " + (i + 1) + " age: ");
            studentAges[i] = input.nextInt();
        }

        // Loop through array using length property and validate voting eligibility
        for (int i = 0; i < studentAges.length; i++) {
            int age = studentAges[i];
            if (age < 0) {
                System.out.println("Invalid age: " + age);
            } else if (age >= 18) {
                System.out.println("The student with the age " + age + " can vote.");
            } else {
                System.out.println("The student with the age " + age + " cannot vote.");
            }
        }

        // Close scanner resource
        input.close();
    }
}