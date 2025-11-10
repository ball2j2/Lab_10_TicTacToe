import java.util.Scanner;

public class TicTacToe {
    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String board[][] = new String[ROWS][COLS];
    private static String currentPlayer = "X";

    public static void main(String[] args) {
        clearBoard();
        Scanner in = new Scanner(System.in);
        int row, col;
        String rowPrompt, colPrompt;
        boolean done = false;

        System.out.println("Welcome to Tic-Tac-Toe !");
        boolean playAgain = true;

        do {
            while (true) {
                rowPrompt = "Player " + currentPlayer + " enter row move (1-3): ";
                colPrompt = "Player " + currentPlayer + " enter col move (1-3): ";
                row = SafeInput.getRangedInt(in, rowPrompt, 1, 3) - 1;
                col = SafeInput.getRangedInt(in, colPrompt, 1, 3) - 1;

                if (isValidMove(row, col)) {
                    board[row][col] = currentPlayer;
                    break;
                } else {
                    System.out.println("Enter a valid move");
                }
            }

            display();

            if (isWin(currentPlayer)) {
                System.out.println("Player " + currentPlayer + " wins!");
                done = true;
            } else if (isTie()) {
                System.out.println("It's a tie!");
                done = true;
            } else {
                // toggle player
                currentPlayer = currentPlayer.equals("X") ? "O" : "X";
            }

            if (done) {
                playAgain = SafeInput.getYNConfirm(in, "Would you like to play again?");
                if (playAgain) {
                    clearBoard();
                    done = false;
                    currentPlayer = "X";
                }
            }

        } while (!done);
    }

    private static void clearBoard() {
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) { // fixed missing col++
                board[row][col] = " ";
            }
        }
    }

    private static void display() {
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                System.out.print(board[row][col]);
                if (col < 2) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (row < 2) {
                System.out.println("---------");
            }
        }
    }

    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals(" ");
    }

    private static boolean isWin(String player) {
        return isRowWin(player) || isColWin(player) || isDiagonalWin(player);
    }

    private static boolean isRowWin(String player) {
        for (int row = 0; row < ROWS; row++) {
            if (board[row][0].equals(player) && board[row][1].equals(player) && board[row][2].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isColWin(String player) {
        for (int col = 0; col < COLS; col++) {
            if (board[0][col].equals(player) && board[1][col].equals(player) && board[2][col].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagonalWin(String player) {
        return (board[0][0].equals(player) && board[1][1].equals(player) && board[2][2].equals(player)) ||
                (board[0][2].equals(player) && board[1][1].equals(player) && board[2][0].equals(player));
    }

    private static boolean isTie() {
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                if (board[row][col].equals(" ")) {
                    return false;
                }
            }
        }
        return true;
    }
}
