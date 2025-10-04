import java.util.Scanner;

public class TicTacToe {
    static char[][] board = new char[3][3];
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeBoard();
        char currentPlayer = 'X';
        boolean gameEnded = false;

        System.out.println("Welcome to Tic-Tac-Toe!");
        printBoard();

        while (!gameEnded) {
            int move = getPlayerMove(currentPlayer);
            placeMove(currentPlayer, move);
            printBoard();

            if (hasPlayerWon(currentPlayer)) {
                System.out.println("Player " + currentPlayer + " wins!");
                gameEnded = true;
            } else if (isBoardFull()) {
                System.out.println("It's a draw!");
                gameEnded = true;
            } else {
                // Switch players
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }

        System.out.println("Game over. Thanks for playing!");
    }

    // Initialize the board with numbers 1-9 representing empty spots
    private static void initializeBoard() {
        int count = 1;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = (char)(count + '0');
                count++;
            }
        }
    }

    // Print the current board state
    private static void printBoard() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.print(" ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2) System.out.print(" | ");
            }
            System.out.println();
            if (i < 2) System.out.println("---+---+---");
        }
        System.out.println();
    }

    // Get player move with validation
    private static int getPlayerMove(char player) {
        int move;
        while (true) {
            System.out.print("Player " + player + ", enter your move (1-9): ");
            if (scanner.hasNextInt()) {
                move = scanner.nextInt();
                if (move >= 1 && move <= 9 && isSpotAvailable(move)) {
                    break;
                } else {
                    System.out.println("Invalid move. Spot already taken or out of range.");
                }
            } else {
                System.out.println("Please enter a valid number (1-9).");
                scanner.next(); // clear invalid input
            }
        }
        return move;
    }

    // Check if the chosen spot is available
    private static boolean isSpotAvailable(int move) {
        int row = (move - 1) / 3;
        int col = (move - 1) % 3;
        return board[row][col] != 'X' && board[row][col] != 'O';
    }

    // Place the player's move on the board
    private static void placeMove(char player, int move) {
        int row = (move - 1) / 3;
        int col = (move - 1) % 3;
        board[row][col] = player;
        System.out.println("Game board updated.");
    }

    // Check if current player has won
    private static boolean hasPlayerWon(char player) {
        // Check rows, columns, and diagonals
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) return true;
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) return true;
        }
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) return true;
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) return true;

        return false;
    }

    // Check if the board is full (no empty spots)
    private static boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] != 'X' && board[i][j] != 'O') {
                    return false;
                }
            }
        }
        return true;
    }
}
