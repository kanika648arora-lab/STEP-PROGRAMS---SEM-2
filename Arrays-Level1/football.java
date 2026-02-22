import java.util.Scanner;

class FootballTeamMeanHeight {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Array to store heights of 11 football players
        int teamSize = 11;
        double[] heights = new double[teamSize];
        double sum = 0.0;

        // Take user input
        System.out.println("Enter heights for " + heights.length + " players (in cm/meters):");
        for (int i = 0; i < heights.length; i++) {
            System.out.print("Player " + (i + 1) + " height: ");
            heights[i] = input.nextDouble();
            sum += heights[i];
        }

        // Compute mean height
        double meanHeight = sum / heights.length;

        System.out.println("The mean height of the football team is: " + meanHeight);

        input.close();
    }
}