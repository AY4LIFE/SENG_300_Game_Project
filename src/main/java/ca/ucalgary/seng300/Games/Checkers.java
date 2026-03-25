package ca.ucalgary.seng300.Games;
import ca.ucalgary.seng300.GameState;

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
    private int lobbyID;


    public Checkers(int lobbyID) {
        this.lobbyID = lobbyID;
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
     * Validates whether a move is legal without applying it.
     * TODO: need to fix this
     * @param move an int[] containing {startRow, startCol, endRow, endCol}
     * @param username the player attempting the move (reserved for future player validation)
     * @return true if the move is legal, false otherwise
     */
    @Override
    public boolean isValidMove(Object move, String username) {
        if (!(move instanceof int[])) {
            return false;
        }
        int[] coords = (int[]) move;
        if (coords.length != 4) {
            return false;
        }
        return checkerboard.isValidMove(coords[0], coords[1], coords[2], coords[3], currentPlayer);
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

    /**
     * @return the name of this game
     */
    @Override
    public String getGameName() {
        return "Checkers";
    }

    /**
     * Returns the current game state as a GameState object
     * @return a GameState representing the current state of the game
     */
    @Override
    public GameState getGameState() {
        GameState state = new GameState(lobbyID);
        state.setBoardData(getBoardStateString());
        state.setGameOver(gameOver);
        if (winnerUsername != null) {
            state.setWinner(winnerUsername);
        }
        return state;
    }


    /**
     * Returns a string representation of the current board to send over internet
     * @return board state as a String
     */
    @Override
    public String getBoardStateString() {
        return checkerboard.toString(); //make it as a string
    }

    /**
     * Resets the game to its initial state so players can play again
     * without creating a new Checkers object.
     */
    @Override
    public void resetGame() { //set everything back to how it was
        checkerboard = new Checkerboard();
        gameOver = false;
        currentPlayer = Checkerboard.BLACK;
        winnerUsername = null;
        appliedMove = false;
        startRow = 0;
        startCol = 0;
        endRow = 0;
        endCol = 0;
    }
}

