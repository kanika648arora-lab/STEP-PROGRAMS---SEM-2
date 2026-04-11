import java.util.Scanner;

public class eligibilityChecker {

    static int[] getStudentAges(Scanner sc) {
        int[] ages = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Enter age of student " +
                    (i + 1) + ": ");

            ages[i] = sc.nextInt();
        }

        return ages;
    }

    static String[][] checkVotingEligibility(int[] ages) {
        String[][] result = new String[ages.length][2];

        for (int i = 0; i < ages.length; i++) {
            result[i][0] = String.valueOf(ages[i]);

            if (ages[i] >= 18) {
                result[i][1] = "True";
            } else {
                result[i][1] = "False";
            }
        }

        return result;
    }

    static void displayResults(String[][] result) {
        System.out.println("\nAge\tCan Vote");

        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i][0] + "\t" +
                    result[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] ages = getStudentAges(sc);

        String[][] result = checkVotingEligibility(ages);

        displayResults(result);

        sc.close();
    }
}