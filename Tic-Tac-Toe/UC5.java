public class UC5 {
    static char[][] board = {
        {'X', '-', 'O'},
        {'-', 'X', '-'},
        {'O', '-', '-'}
    };

    static boolean isValidMove(int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        if (board[row][col] != '-') {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {
        int row = 1;
        int col = 1;

        System.out.println(isValidMove(row, col));
    }
}