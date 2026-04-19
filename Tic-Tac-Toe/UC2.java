import java.util.Random;

public class UC2 {
    static char humanSymbol;
    static char computerSymbol;
    static String currentPlayer;

    public static void main(String[] args) {
        Random random = new Random();

        int toss = random.nextInt(2);

        if (toss == 0) {
            humanSymbol = 'X';
            computerSymbol = 'O';
            currentPlayer = "Human";
        } else {
            humanSymbol = 'O';
            computerSymbol = 'X';
            currentPlayer = "Computer";
        }

        System.out.println("Human Symbol: " + humanSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
        System.out.println("First Turn: " + currentPlayer);
    }
}