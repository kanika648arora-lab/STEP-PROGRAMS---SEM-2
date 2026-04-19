import java.util.Random;

public class UC7 {
    static char[][] board = {
        {'X', '-', 'O'},
        {'-', 'X', '-'},
        {'O', '-', '-'}
    };

    static void computerMove() {
        Random random = new Random();

        int row, col;

        do {
            int slot = random.nextInt(9) + 1;

            row = (slot - 1) / 3;
            col = (slot - 1) % 3;

        } while (board[row][col] != '-');

        board[row][col] = 'O';

        System.out.println("Computer selected row: " + row);
        System.out.println("Computer selected column: " + col);
    }

    public static void main(String[] args) {
        computerMove();
    }
}