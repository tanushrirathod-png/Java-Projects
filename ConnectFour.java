import java.util.Scanner;

public class ConnectFour {

static final int ROWS = 6;
static final int COLS = 7;
static char[][] board = new char[ROWS][COLS];
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    // Initialize the board
    for (int r = 0; r < ROWS; r++) {
        for (int c = 0; c < COLS; c++) {
            board[r][c] = '.';
        }
    }
    System.out.println("================================");
    System.out.println("       CONNECT FOUR GAME");
    System.out.println("================================");
    System.out.println("Player 1: X");
    System.out.println("Player 2: O");
    System.out.println("Connect four symbols to win!");
    char player = 'X';
    int moves = 0;
    while (true) {
        printBoard();
        System.out.print(
            "Player " + player +
            ", choose a column (1-7): "
        );
        if (!sc.hasNextInt()) {
            System.out.println("Please enter a number from 1 to 7.");
            sc.next();
            continue;
        }
        int col = sc.nextInt() - 1;
        if (col < 0 || col >= COLS) {
            System.out.println("Invalid column! Choose 1-7.");
            continue;
        }
        int row = -1;
        // Find the lowest empty position
        for (int r = ROWS - 1; r >= 0; r--) {
            if (board[r][col] == '.') {
                row = r;
                break;
            }
        }
        if (row == -1) {
            System.out.println("Column is full! Choose another.");
            continue;
        }
        board[row][col] = player;
        moves++;
        if (checkWin(row, col, player)) {
            printBoard();
            System.out.println("Player " + player + " WINS!");
            break;
        }
        if (moves == ROWS * COLS) {
            printBoard();
            System.out.println("It's a draw!");
            break;
        }
        // Switch player
        player = (player == 'X') ? 'O' : 'X';
    }
    sc.close();
}
static void printBoard() {
    System.out.println();
    for (int c = 1; c <= COLS; c++) {
        System.out.print(" " + c + " ");
    }
    System.out.println();
    for (int r = 0; r < ROWS; r++) {
        for (int c = 0; c < COLS; c++) {
            System.out.print(" " + board[r][c] + " ");
        }
        System.out.println();
    }
    System.out.println();
}
static boolean checkWin(int row, int col, char player) {
    int[][] directions = {
        {0, 1},   // Horizontal
        {1, 0},   // Vertical
        {1, 1},   // Diagonal
        {1, -1}   // Other diagonal
    };
    for (int[] d : directions) {
        int count = 1;
        count += countDirection(
            row, col, d[0], d[1], player
        );
        count += countDirection(
            row, col, -d[0], -d[1], player
        );
        if (count >= 4) {
            return true;
        }
    }
    return false;
}
static int countDirection(
    int row, int col,
    int dr, int dc,
    char player
) {
    int count = 0;
    int r = row + dr;
    int c = col + dc;
    while (
        r >= 0 && r < ROWS &&
        c >= 0 && c < COLS &&
        board[r][c] == player
    ) {
        count++;
        r += dr;
        c += dc;
    }
    return count;
}

}