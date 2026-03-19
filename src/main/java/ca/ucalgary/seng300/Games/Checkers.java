package ca.ucalgary.seng300.Games;
import java.util.Scanner;

// TODO: Recode as needed
// TODO: Need Player class to get username (for startGame and getWinner)

/**
 * The Checkers class handles game loop logic, such as switching turns and declaring when the game is over.
 */
public class Checkers implements IGame {
    private Checkerboard checkerboard;
    private boolean gameOver;
    private int currentPlayer; // TODO: Change to String (username)
    private String winnerUsername; // TODO: Add to methods
    private boolean appliedMove;
    private Scanner scanner;

    public Checkers() {
        checkerboard = new Checkerboard();
        gameOver = false;
        currentPlayer = Checkerboard.BLACK;
        scanner = new Scanner(System.in);
    }

    @Override
    public void startGame() {
        while (true) {
            checkerboard.printBoard();
            // Tell the player who is starting
            if (currentPlayer == Checkerboard.BLACK)
                System.out.println("Black's turn");
            else
                System.out.println("Red's turn");

            // Ask the user which piece they want to play and where they want to place it
            System.out.print("Enter start row: ");
            int startRow = scanner.nextInt();

            System.out.print("Enter start col: ");
            int startCol = scanner.nextInt();

            System.out.print("Enter end row: ");
            int endRow = scanner.nextInt();

            System.out.print("Enter end col: ");
            int endCol = scanner.nextInt();

            appliedMove = checkerboard.movePiece(startRow, startCol, endRow, endCol, currentPlayer);// Validate the move
            if (appliedMove) {
                int winner = checkerboard.checkWin(); // Checks if there is already declared a winner
                if (winner != Checkerboard.EMPTY){
                    if (winner == Checkerboard.BLACK) {
                        // set winnerUsername to BLACK
                        System.out.println("\nBLACK Wins!!!"); // TODO: Possibly delete later
                    }
                    else {
                        // set winnerUsername to RED
                        System.out.println("\nRED Wins!!!"); // TODO: Possible delete later
                    }
                    gameOver = true;
                    break;
                }
                // If there isn't, switch turns
                if (currentPlayer == Checkerboard.BLACK) currentPlayer = Checkerboard.RED;
                else currentPlayer = Checkerboard.BLACK;
            } else System.out.println("Invalid move"); // Also announce invalid move if necessary
        }
    }

    @Override
    public Boolean applyMove() {
        return appliedMove;
    }

    @Override
    public Boolean isGameOver() {
        return gameOver;
    }

    @Override
    public String getWinner() {
        return winnerUsername;
    }
}
