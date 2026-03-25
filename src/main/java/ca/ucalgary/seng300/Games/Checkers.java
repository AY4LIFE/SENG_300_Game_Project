package ca.ucalgary.seng300.Games;
import java.util.Scanner;

// TODO: Recode as needed
// TODO: Need Player class to get username (for getWinner)

/**
 * The Checkers class handles game loop logic, such as switching turns and declaring when the game is over.
 */
public class Checkers implements IGame {
    private Checkerboard checkerboard;
    private boolean gameOver;
    private int currentPlayer;
    private String winnerUsername;
    private boolean appliedMove;
    private int startRow;
    private int startCol;
    private int endRow;
    private int endCol;
    private Scanner scanner;

    public Checkers() {
        checkerboard = new Checkerboard();
        gameOver = false;
        currentPlayer = Checkerboard.BLACK;
        scanner = new Scanner(System.in);
    }

    public void getPositions() {
        System.out.print("Enter start row: ");
        int startRow = scanner.nextInt();

        System.out.print("Enter start col: ");
        int startCol = scanner.nextInt();

        System.out.print("Enter end row: ");
        int endRow = scanner.nextInt();

        System.out.print("Enter end col: ");
        int endCol = scanner.nextInt();
    }

    @Override
    public void startGame() {
        while (!gameOver) {
            checkerboard.printBoard();
            // Tell the player who is starting
            if (currentPlayer == Checkerboard.BLACK)
                System.out.println("Black's turn");
            else
                System.out.println("Red's turn");

            // Ask the user which piece they want to play and where to place it
            getPositions();
            // Validate the move
            appliedMove = checkerboard.movePiece(startRow, startCol, endRow, endCol, currentPlayer);
            boolean canJumpAgain = checkerboard.canJumpAgain(endRow, endCol);
            while (appliedMove && canJumpAgain) {
                getPositions();
                appliedMove = checkerboard.movePiece(startRow, startCol, endRow, endCol, currentPlayer);
                canJumpAgain = checkerboard.canJumpAgain(endRow, endCol);
            }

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
                if (currentPlayer == Checkerboard.BLACK)
                    currentPlayer = Checkerboard.RED;
                else
                    currentPlayer = Checkerboard.BLACK;
            }
            else
                System.out.println("Invalid move"); // Also announce invalid move if necessary
        }
    }

    /**
     * Applies a move passed as an Object.
     * Expects the move to be an int array: [startRow, startCol, endRow, endCol].
     * @param move an int[] containing {startRow, startCol, endRow, endCol}
      * @return true if the move was valid and applied, false otherwise
     */
    @Override
    public boolean applyMove(Object move) {
        if (!(move instanceof int[])) {
            return false; //move needs to be a int array
        }
        int[] coords = (int[]) move;
        if (coords.length != 4) {
            return false; //invalid move becuase we need the 4 param
        }
        startRow = coords[0];
        startCol = coords[1];
        endRow= coords[2];
        endCol =coords[3];
        appliedMove = checkerboard.movePiece(startRow, startCol, endRow, endCol, currentPlayer);
        //function to move the piece

        return appliedMove;
    }

    /**
     * @return true if game ended, false otherwise
     */
    @Override
    public boolean isGameOver() {
        return gameOver;
    }

    /**
     * @return the winners username or null if no winner yet
     */
    @Override
    public String getWinner() {
        return winnerUsername;
    }

    







}

