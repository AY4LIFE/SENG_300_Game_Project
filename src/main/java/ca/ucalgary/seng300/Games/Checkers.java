package ca.ucalgary.seng300.Games;
import ca.ucalgary.seng300.GameState;
import ca.ucalgary.seng300.Player;

import java.util.Scanner;

// TODO: Recode as needed
// TODO: Need Player class to get username (for getWinner)

/**
 * The Checkers class handles game loop logic, such as switching turns and declaring when the game is over.
 */
public class Checkers implements IGame {
    private Checkerboard checkerboard;
    private boolean gameOver;

    private Player playerOne;
    private Player playerTwo;
    private Player currentPlayer;
    private Player winner;

    private int currentPlayerColor;

    private boolean appliedMove;
    private int startRow;
    private int startCol;
    private int endRow;
    private int endCol;
    private Scanner scanner;
    private int lobbyID;


    public Checkers(int lobbyID, Player playerOne, Player playerTwo) {
        this.lobbyID = lobbyID;
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.currentPlayer = playerOne;
        this.currentPlayerColor = Checkerboard.BLACK; // BLACK always starts
        this.checkerboard = new Checkerboard();
        this.gameOver = false;
        this.scanner = new Scanner(System.in);
    }

    // --- UI helpers ---

    public Checkerboard getCheckerboard() { return checkerboard; }
    public Player getCurrentPlayer() { return currentPlayer; }
    public int getCurrentPlayerColor() { return currentPlayerColor; }

    /** Switches the current player and color. Called by UI after a successful move. */
    public void changePlayer() {
        if (currentPlayerColor == Checkerboard.BLACK) {
            currentPlayer = playerTwo;
            currentPlayerColor = Checkerboard.RED;
        } else {
            currentPlayer = playerOne;
            currentPlayerColor = Checkerboard.BLACK;
        }
    }

    /**
     * Checks the board for a winner and marks the game over if found.
     * @return true if the game is over.
     */
    public boolean checkAndMarkWinner() {
        int winnerColor = checkerboard.checkWin();
        if (winnerColor == Checkerboard.BLACK) {
            winner = playerOne;
            gameOver = true;
            return true;
        } else if (winnerColor == Checkerboard.RED) {
            winner = playerTwo;
            gameOver = true;
            return true;
        }
        return false;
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
            // Tell the player whose turn it is using their username
            System.out.println(currentPlayer.getUsername() + "'s turn");

            getPositions();
            appliedMove = checkerboard.movePiece(startRow, startCol, endRow, endCol, currentPlayerColor);
            boolean canJumpAgain = checkerboard.canJumpAgain(endRow, endCol);

            // Allow chained jumps if available
            while (appliedMove && canJumpAgain) {
                getPositions();
                appliedMove = checkerboard.movePiece(startRow, startCol, endRow, endCol, currentPlayerColor);
                canJumpAgain = checkerboard.canJumpAgain(endRow, endCol);
            }

            if (appliedMove) {
                int winnerColor = checkerboard.checkWin();
                if (winnerColor != Checkerboard.EMPTY) {
                    // Determine which Player object won based on the int colour
                    if (winnerColor == Checkerboard.BLACK) {
                        winner = playerOne;
                    } else {
                        winner = playerTwo;
                    }
                    System.out.println("\n" + winner.getUsername() + " Wins!!!");
                    gameOver = true;
                    break;
                }
                // Switch both the Player object and the int colour together so they stay in sync
                if (currentPlayerColor == Checkerboard.BLACK) {
                    currentPlayer = playerTwo;
                    currentPlayerColor = Checkerboard.RED;
                } else {
                    currentPlayer = playerOne;
                    currentPlayerColor = Checkerboard.BLACK;
                }
            } else {
                MoveResult result = checkerboard.validateMove(startRow, startCol, endRow, endCol, currentPlayerColor);
                if (result != MoveResult.SUCCESS){
                    System.out.println("Invalid Move: " + result);
                    return;
                }
            }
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
        appliedMove = checkerboard.movePiece(startRow, startCol, endRow, endCol, currentPlayerColor);
        //function to move the piece

        return appliedMove;
    }

    /**
     * Validates whether a move is legal without applying it.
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
        MoveResult result = checkerboard.validateMove(coords[0], coords[1], coords[2], coords[3], currentPlayerColor);
        return result == MoveResult.SUCCESS;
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
        return winner != null ? winner.getUsername() : null; // use Player object, not a plain string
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
        if (winner != null) {
            state.setWinner(winner.getUsername()); // use Player object, not a plain string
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
        currentPlayer = playerOne; // reset to Player object
        currentPlayerColor = Checkerboard.BLACK; // reset int colour alongside Player so they stay in sync
        winner = null;
        startRow = 0;
        startCol = 0;
        endRow = 0;
        endCol = 0;
    }
}

