/**
 * Tic Tac Toe Game - Command Line Version
 * 
 * This is a complete implementation of a two-player Tic Tac Toe game in Java.
 * Players alternate turns entering row and column (0-2) to place 'X' or 'O'.
 * The game validates inputs, checks for wins/draws, and offers replay.
 * 
 * How to Play:
 * 1. Run the program.
 * 2. Player 1 ('X') enters move as "row column" (e.g., "0 1").
 * 3. Game displays board after each move.
 * 4. Invalid moves are rejected; re-enter.
 * 5. Game ends with winner/draw announcement and replay option.
 * 
 * Compile: javac TicTacToe.java
 * Run: java TicTacToe
 */

import java.util.Scanner;
import java.util.Arrays;

public class TicTacToe {
    private static char[][] board = new char[3][3];
    private static char currentPlayer = 'X';
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean playAgain = true;
        printInstructions();

        while (playAgain) {
            initializeBoard();
            boolean gameWon = false;
            int moves = 0;

            while (!gameWon && moves < 9) {
                printBoard();
                makeMove();
                moves++;
                if (checkWin()) {
                    printBoard();
                    System.out.println("Player " + currentPlayer + " wins!");
                    gameWon = true;
                } else if (moves == 9) {
                    printBoard();
                    System.out.println("It's a draw!");
                }
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }

            playAgain = askPlayAgain();
        }
        System.out.println("Thanks for playing!");
    }

    /**
     * Prints game instructions to console.
     */
    private static void printInstructions() {
        System.out.println("=== TIC TAC TOE ===");
        System.out.println("Enter moves as 'row column' (0-2). Example: 0 1");
        System.out.println("Rows/columns: 0=top/left, 2=bottom/right\n");
    }

    /**
     * Initializes 3x3 board with empty spaces.
     */
    private static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            Arrays.fill(board[i], ' ');
        }
    }

    /**
     * Displays current board state with numbered rows/columns.
     */
    private static void printBoard() {
        System.out.println("\n  0 1 2");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2) System.out.print("|");
            }
            System.out.println();
            if (i < 2) System.out.println("  -----");
        }
        System.out.println();
    }

    /**
     * Handles player input, validation, and board update.
     */
    private static void makeMove() {
        int row, col;
        while (true) {
            System.out.print("Player " + currentPlayer + ", enter row column: ");
            if (scanner.hasNextInt()) {
                row = scanner.nextInt();
                if (scanner.hasNextInt()) {
                    col = scanner.nextInt();
                    if (isValidMove(row, col)) {
                        board[row][col] = currentPlayer;
                        return;
                    } else {
                        System.out.println("Cell occupied or out of bounds (0-2). Try again.");
                    }
                } else {
                    scanner.next(); // clear invalid input
                    System.out.println("Invalid input. Enter two numbers 0-2.");
                }
            } else {
                scanner.next(); // clear invalid input
                System.out.println("Invalid input. Enter two numbers 0-2.");
            }
        }
    }

    /**
     * Validates move: in bounds, empty cell.
     */
    private static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ';
    }

    /**
     * Checks rows, columns, diagonals for winner.
     * @return true if current player has three in a row.
     */
    private static boolean checkWin() {
        // Rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == currentPlayer && board[i][1] == currentPlayer && board[i][2] == currentPlayer) {
                return true;
            }
        }
        // Columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == currentPlayer && board[1][j] == currentPlayer && board[2][j] == currentPlayer) {
                return true;
            }
        }
        // Diagonals
        if (board[0][0] == currentPlayer && board[1][1] == currentPlayer && board[2][2] == currentPlayer) {
            return true;
        }
        if (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer) {
            return true;
        }
        return false;
    }

    /**
     * Asks if players want to replay.
     */
    private static boolean askPlayAgain() {
        System.out.print("Play again? (y/n): ");
        String response = scanner.next().toLowerCase();
        return response.equals("y") || response.equals("yes");
    }
}
