package ca.ucalgary.seng300.Games;

import ca.ucalgary.seng300.GameState;
import ca.ucalgary.seng300.Player;

import java.util.Scanner;

/**
 * The Connect4 class currently stores the pieces, the board, and all the logic for validation of moves and
 * for the gameplay loop
 *
 * Could split this up the same way checkers is into:
 * 1 class to class stores pieces, validates moves, and knows piece counts
 * Another class that handles game loop logic, such as switching turns and declaring when the game is over.
 */

public class Connect4 implements IGame {
    // Updated the game, the fields need to be non static so that the instances don't share the same state

    private String[][] board; // reminder it goes: [ROW][COL]
    private boolean gameOver;
    private int[] mostRecentMove;
    private Scanner scanner;
    private int lobbyID;

    private Player playerOne;
    private Player playerTwo;
    private Player currentPlayer;
    private Player winner;

    private static final int ROWS = 6;
    private static final int COLS = 7;
    public static final String PLAYER_ONE_TOKEN = "🔴";
    public static final String PLAYER_TWO_TOKEN = "🟡";
    public static final String EMPTY_SPACE = "⚫";
    //  ⚫   🔴   🟡 for copy and pasting convenience

    /**
     * Constructor for each game Object
     * @param lobbyID the passed in lobby ID for the game
     */
    public Connect4(int lobbyID, Player playerOne, Player playerTwo) {
        this.lobbyID = lobbyID;
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.currentPlayer = playerOne; // playerOne always starts
        this.board = new String[ROWS][COLS];
        this.gameOver = false;
        this.winner = null;
        this.mostRecentMove = new int[]{0, 0};
        this.scanner = new Scanner(System.in);
    }

    private String getCurrentPlayerToken() {
        if (currentPlayer == playerOne) {
            return PLAYER_ONE_TOKEN;
        } else {
            return PLAYER_TWO_TOKEN;
        }
    }

    // IGame interface required methods follow:
    /**
     * This function initializes the game board for a new game of Connect 4
     * Sets all the available spots in Connect_Four_Board to Empty_Space token
     */
    @Override
    public void startGame() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                board[i][j] = EMPTY_SPACE;
            }
        }
        System.out.println("The current player is: " + currentPlayer.getUsername());
    }

    /**
     * Applies a move for the current player by dropping a token into the specified column.
     * Expects move to be an Integer representing a column
     * @return is boolean for if the latest move was valid and applied, true it was, false is wasn't
     */
    @Override
    public boolean applyMove(Object move) {
        if (!isValidMove(move, null)) {
            return false;
        }
        int columnChoice = (Integer) move - 1; // 1-7 to array index (0-6)

        // Drop the token to the lowest available row in the chosen column
        for (int i = ROWS - 1; i >= 0; i--) {
            if (board[i][columnChoice].equals(EMPTY_SPACE)) {
                board[i][columnChoice] = getCurrentPlayerToken();
                mostRecentMove[0] = i;
                mostRecentMove[1] = columnChoice;
                break; //apply the move and then break
            }
        }
        return true;
    }

    /**
     * Validates whether a move is legal without applying it.
     * Checks that the move is an Integer in range 1-7 and that the column is not full.
     * @param move an Integer representing the column (1-7)
     * @param username the player attempting the move (reserved for future player validation)
     * @return true if the move is legal, false otherwise
     */
    @Override
    public boolean isValidMove(Object move, String username) {
        if (!(move instanceof Integer)) {
            return false;
        }
        int columnChoice = (Integer) move;
        if (columnChoice < 1 || columnChoice > COLS) {
            return false;
        }
        return columnHasSpace(columnChoice - 1);
    }


    /**
     * @return the gameOver boolean, true if the game is over, false if it isn't
     */
    @Override
    public boolean isGameOver() {
        return gameOver;
    }

    /**
     * @return a String containing the winner in it or null if not determined yet
     */
    @Override
    public String getWinner() {
        if (winner != null) {
            return winner.getUsername();
        } else {
            return null;
        }
    }

    /**
     * @return the name of this game
     */
    @Override
    public String getGameName() {
        return "Connect4";
    }

    /**
     * Returns the current game state as a GameState object.
     * @return a GameState representing the current state of the game
     */
    @Override
    public GameState getGameState() {
        GameState state = new GameState(lobbyID);
        state.setBoardData(getBoardStateString());
        state.setGameOver(gameOver);
        if (winner != null) {
            state.setWinner(winner.getUsername());
        }
        return state;
    }


    /**
     * Returns a string representation of the current board, suitable for sending to clients.
     * @return board state as a String
     */
    @Override
    public String getBoardStateString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                sb.append(board[i][j]).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    /**
     * Resets the game to its initial state so players can play again
     * without creating a new Connect4 object.
     */
    @Override
    public void resetGame() {
        gameOver = false;
        currentPlayer = playerOne;
        winner = null;
        mostRecentMove = new int[]{0, 0};
        startGame(); // re-initializes the board
    }

    // --- UI helpers ---

    public String[][] getBoard() { return board; }
    public Player getCurrentPlayer() { return currentPlayer; }
    public int[] getMostRecentMove() { return mostRecentMove; }

    /** Marks the current player as winner and ends the game. Called by UI after checkWinner(). */
    public void markCurrentPlayerAsWinner() { winner = currentPlayer; gameOver = true; }

    /** Marks the game as a tie. Called by UI after checkForTies(). */
    public void markTie() { gameOver = true; }

    /**
     * This function changes the current player from 🔴 to 🟡 and vice versa
     */
    public void changePlayer() {
        if (currentPlayer == playerOne) {
            currentPlayer = playerTwo;
        } else {
            currentPlayer = playerOne;
        }
        System.out.println("The Current Player is: " + currentPlayer.getUsername());
    }
    /**
     * This functions prints out what Connect_Four_Board currently looks like
     */
    public void printBoard() {
        System.out.println("The Board currently looks like: ");
        System.out.println("_1____2____3____4_____5____6____7____");
        for (int i = 0; i < ROWS; i++) {
            System.out.print("| ");
            for (int j = 0; j < COLS; j++) {
                System.out.print(board[i][j]);
                System.out.print(" | ");
            }
            System.out.println();
        }
        System.out.println("=====================================");
    }
    /**
     * @return a boolean, true if the board is completely full, false if there's empty spaces
     */
    public boolean checkForTies() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                if (board[i][j].equals(EMPTY_SPACE)) {
                    return false; // false, not a tie, there's empty spaces
                }
            }
        }
        return true; // If it makes it here it's gone through the entire array and found no empty spaces, it is a tie
    }
    /**
     *
     * @param col is the column the player is currently trying to place a token in
     * @return is a boolean, true is the column has available space, false if it doesn't
     */
    public boolean columnHasSpace(int col) {
        for (int i = 0; i < ROWS; i++) {
            if (board[i][col].equals(EMPTY_SPACE)) {
                return true; // True it does
            }
        }
        return false; // False it doesn't
    }
    // Check if the most recent move cause someone to win

    /**
     *
     * @param startingRow is the row the most recently performed move was put into
     * @param startingCol is the column the most recently performed move was put into
     * @return is a boolean, true if a winner has been declared, false if a winner hasn't been declared
     */
    public boolean checkWinner(int startingRow, int startingCol) {
        // Use the most recent move and helper function countMatchingTokens() to see if the move has won the game
        int[][] offsets = { // Make the following negative to go in the opposite direction
                {0, 1}, // Horizontally <- ->
                {1, 0}, // Vertically ^ V
                {1, 1}, // Diagonally \
                {1, -1} // Diagonally /
        };
        for (int[] offset : offsets) {
            int rowOffset = offset[0];
            int colOffset = offset[1];
            int count = 1; // starts at one because we're using a recently placed move to check
            count += countMatchingTokens(startingRow, startingCol, rowOffset, colOffset);
            count += countMatchingTokens(startingRow, startingCol, -rowOffset, -colOffset);
            if (count >= 4) {
                return true; // Winner
            }
        }
        return false; // No winner yet
    }
    /**
     * checkWinners helper function to count the tokens that are matching
     * @param startingRow which row to start at when checking for tokens
     * @param startingCol which column to start at when checking for tokens
     * @param rowOffset what's added to Starting_Col to check for tokens in a row
     * @param colOffset what's added to Starting_Row to check for tokens in a row
     * @return an integer representing the number of matching tokens
     */
    public int countMatchingTokens(int startingRow, int startingCol, int rowOffset, int colOffset) {
        int matchingTokens = 0;
        int checkRow = startingRow + rowOffset;
        int checkCol = startingCol + colOffset;
        while (true) {
            // Make sure we're on the board
            if (checkRow < 0 || checkRow >= ROWS) {
                break;
            }
            if (checkCol < 0 || checkCol >= COLS) {
                break;
            }
            if (!board[checkRow][checkCol].equals(getCurrentPlayerToken())) {
                break;
            }
            // Token matches increment count
            matchingTokens++;
            checkRow += rowOffset;
            checkCol += colOffset;
        }
        return matchingTokens;
    }
    // Method to check for legality and add a token to the board

    /**
     * this function checks the legality of a move and adds the token to the board
     */
    public void dropToken() {
        boolean inquire = true;
        while (inquire) {
            System.out.println("Where do you want to drop your token? (Pick a Column 1-7): ");
            String column = scanner.nextLine().trim();
            if (!column.matches("[1-7]")) {
                System.out.println("Invalid column, choose a number between 1-7");
                continue;
            }
            // FIX: dropToken() now delegates to applyMove() and isValidMove() instead of
            //      duplicating the validation logic inline
            int columnChoice = Integer.parseInt(column);
            if (!isValidMove(columnChoice, null)) {
                System.out.println("That column is full! Choose a different one!");
                continue;
            }
            applyMove(columnChoice);
            inquire = false;
        }
    }

    /**
     * Basic gameplay loop for Connect4, done in main for testing
     */
    public void playGame() {
        startGame();
        while (!isGameOver()) {
            printBoard();
            dropToken();
            boolean hasWinner = checkWinner(mostRecentMove[0], mostRecentMove[1]);
            boolean tie = checkForTies();
            if (hasWinner) {
                printBoard();
                winner = currentPlayer;
                System.out.println("The winner is: " + winner.getUsername());

                gameOver = true;
                break;
            } else if (tie) {
                printBoard();
                System.out.println("Tie game!");
                gameOver = true;
                break;
            }
            changePlayer();
        }
    }
}