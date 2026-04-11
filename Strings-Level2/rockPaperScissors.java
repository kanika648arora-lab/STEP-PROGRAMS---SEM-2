import java.util.Scanner;

public class rockPaperScissors {

    static String getComputerChoice() {
        int choice = (int) (Math.random() * 3);

        if (choice == 0) {
            return "Rock";
        } else if (choice == 1) {
            return "Paper";
        } else {
            return "Scissors";
        }
    }

    static String findWinner(String user, String computer) {

        if (user.equals(computer)) {
            return "Draw";
        }

        if (user.equals("Rock") &&
                computer.equals("Scissors")) {
            return "User";
        }

        if (user.equals("Paper") &&
                computer.equals("Rock")) {
            return "User";
        }

        if (user.equals("Scissors") &&
                computer.equals("Paper")) {
            return "User";
        }

        return "Computer";
    }

    static String[][] calculateStatistics(
            int userWins, int computerWins, int draws, int games) {

        String[][] result = new String[2][3];

        double userPercentage =
                (double) userWins / games * 100;

        double computerPercentage =
                (double) computerWins / games * 100;

        result[0][0] = "User";
        result[0][1] = String.valueOf(userWins);
        result[0][2] = String.format("%.2f", userPercentage);

        result[1][0] = "Computer";
        result[1][1] = String.valueOf(computerWins);
        result[1][2] = String.format("%.2f", computerPercentage);

        return result;
    }

    static void displayResults(String[][] games,
            String[][] statistics, int draws) {

        System.out.println("\nGame Results");
        System.out.println("Game\tUser\tComputer\tWinner");

        for (int i = 0; i < games.length; i++) {
            System.out.println((i + 1) + "\t" +
                    games[i][0] + "\t" +
                    games[i][1] + "\t\t" +
                    games[i][2]);
        }

        System.out.println("\nWinning Statistics");
        System.out.println("Player\tWins\tPercentage");

        for (int i = 0; i < statistics.length; i++) {
            System.out.println(statistics[i][0] + "\t" +
                    statistics[i][1] + "\t" +
                    statistics[i][2] + "%");
        }

        System.out.println("Draws: " + draws);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of games: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Enter a valid number of games");
            sc.close();
            return;
        }

        String[][] games = new String[n][3];

        int userWins = 0;
        int computerWins = 0;
        int draws = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("\nGame " + (i + 1));

            System.out.print("Enter Rock, Paper or Scissors: ");
            String user = sc.next();

            user = user.substring(0, 1).toUpperCase() +
                    user.substring(1).toLowerCase();

            if (!user.equals("Rock") &&
                    !user.equals("Paper") &&
                    !user.equals("Scissors")) {
                System.out.println("Invalid choice. Try again.");
                i--;
                continue;
            }

            String computer = getComputerChoice();
            String winner = findWinner(user, computer);

            games[i][0] = user;
            games[i][1] = computer;
            games[i][2] = winner;

            if (winner.equals("User")) {
                userWins++;
            } else if (winner.equals("Computer")) {
                computerWins++;
            } else {
                draws++;
            }
        }

        String[][] statistics = calculateStatistics(
                userWins, computerWins, draws, n);

        displayResults(games, statistics, draws);

        sc.close();
    }
}