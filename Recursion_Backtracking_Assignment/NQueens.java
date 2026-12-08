public class NQueens {
    static int n;
    static int[] board;
    static boolean[] columns, diagonalDown, diagonalUp;
    static int solutions;

    static boolean solve(int row, boolean firstOnly) {
        if (row == n) {
            solutions++;
            printBoard();
            return firstOnly;
        }
        for (int col = 0; col < n; col++) {
            int d1 = row - col + n - 1;
            int d2 = row + col;
            if (!columns[col] && !diagonalDown[d1] && !diagonalUp[d2]) {
                board[row] = col;
                columns[col] = diagonalDown[d1] = diagonalUp[d2] = true;
                if (solve(row + 1, firstOnly)) return true;
                columns[col] = diagonalDown[d1] = diagonalUp[d2] = false;
            }
        }
        return false;
    }

    static void printBoard() {
        System.out.println("Solution " + solutions);
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) System.out.print(board[r] == c ? "Q " : ". ");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        n = args.length == 0 ? 4 : Integer.parseInt(args[0]);
        if (n < 1) {
            System.out.println("N must be positive");
            return;
        }
        board = new int[n];
        columns = new boolean[n];
        diagonalDown = new boolean[2 * n - 1];
        diagonalUp = new boolean[2 * n - 1];
        solve(0, false);
        System.out.println("Total solutions: " + solutions);
    }
}
