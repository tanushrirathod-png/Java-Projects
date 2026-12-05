import java.util.Scanner;

public class TicTacToe {

    static char[][] board = {
        {'1', '2', '3'},
        {'4', '5', '6'},
        {'7', '8', '9'}
    };

    static char currentPlayer = 'X';

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int move;
        boolean gameOver = false;

        System.out.println("Welcome to Tic Tac Toe!");

        while (!gameOver) {

            printBoard();

            System.out.println("Player " + currentPlayer +
                               ", enter your position (1-9):");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a number!");
                sc.next();
                continue;
            }

            move = sc.nextInt();

            if (move < 1 || move > 9) {
                System.out.println("Invalid position!");
                continue;
            }

            int row = (move - 1) / 3;
            int col = (move - 1) % 3;

            if (board[row][col] == 'X' ||
                board[row][col] == 'O') {

                System.out.println("Position already occupied!");
                continue;
            }

            board[row][col] = currentPlayer;

            if (checkWinner()) {
                printBoard();
                System.out.println("Player " +
                                   currentPlayer + " Wins!");
                gameOver = true;
            }
            else if (isDraw()) {
                printBoard();
                System.out.println("Match Draw!");
                gameOver = true;
            }
            else {
                currentPlayer =
                    (currentPlayer == 'X') ? 'O' : 'X';
            }
        }

        sc.close();
    }

    static void printBoard() {

        System.out.println();

        for (int i = 0; i < 3; i++) {
            System.out.println(
                " " + board[i][0] + " | " +
                board[i][1] + " | " + board[i][2]
            );

            if (i < 2) {
                System.out.println("---|---|---");
            }
        }

        System.out.println();
    }

    static boolean checkWinner() {

        for (int i = 0; i < 3; i++) {

            if (board[i][0] == currentPlayer &&
                board[i][1] == currentPlayer &&
                board[i][2] == currentPlayer)
                return true;

            if (board[0][i] == currentPlayer &&
                board[1][i] == currentPlayer &&
                board[2][i] == currentPlayer)
                return true;
        }

        if (board[0][0] == currentPlayer &&
            board[1][1] == currentPlayer &&
            board[2][2] == currentPlayer)
            return true;

        if (board[0][2] == currentPlayer &&
            board[1][1] == currentPlayer &&
            board[2][0] == currentPlayer)
            return true;

        return false;
    }

    static boolean isDraw() {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (board[i][j] != 'X' &&
                    board[i][j] != 'O')
                    return false;
            }
        }

        return true;
    }
}