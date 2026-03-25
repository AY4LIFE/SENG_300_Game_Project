package ca.ucalgary.seng300.Games;

import ca.ucalgary.seng300.GameState;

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
    private String currentPlayer; // Red starts
    private String winnerUsername;
    private int[] mostRecentMove;
    private Scanner scanner;
    private int lobbyID;

    private static final int ROWS = 6;
    private static final int COLS = 7;
    private static final String PLAYER_ONE_TOKEN = "🔴";
    private static final String PLAYER_TWO_TOKEN = "🟡";
    private static final String EMPTY_SPACE = "⚫";
    //  ⚫   🔴   🟡 for copy and pasting convenience

    /**
     * Constructor for each game Object
     * @param lobbyID the passed in lobby ID for the game
     */
    public Connect4(int lobbyID) {
        this.lobbyID = lobbyID;
        this.board = new String[ROWS][COLS];
        this.gameOver = false;
        this.currentPlayer = PLAYER_ONE_TOKEN; // Red starts
        this.winnerUsername = null;
        this.mostRecentMove = new int[]{0, 0};
        this.scanner = new Scanner(System.in);
    }

    // IGame interface required methods follow:
    /**
     * This function initializes the game board for a new game of Connect 4
     * Sets all the available spots in Connect_Four_Board to Empty_Space token
     */
    public void startGame() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                board[i][j] = EMPTY_SPACE;
            }
        }
        System.out.println("The current player is: " + currentPlayer);
    }

    /**
     * Applies a move for the current player by dropping a token into the specified column.
     * Expects move to be an Integer representing a column
     * @return is boolean for if the latest move was valid and applied, true it was, false is wasn't
     */
    public boolean applyMove(Object move) {
        if (!isValidMove(move, null)) {
            return false;
        }
        int columnChoice = (Integer) move - 1; // 1-7 to array index (0-6)

        // Drop the token to the lowest available row in the chosen column
        for (int i = ROWS - 1; i >= 0; i--) {
            if (board[i][columnChoice].equals(EMPTY_SPACE)) {
                board[i][columnChoice] = currentPlayer;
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
    public boolean isGameOver() {
        return gameOver;
    }

    /**
     * @return a String containing the winner in it or null if not determined yet
     */
    public String getWinner() {
        return winnerUsername;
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
        if (winnerUsername != null) {
            state.setWinner(winnerUsername);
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
     * This function changes the current player from 🔴 to 🟡 and vice versa
     */
    public void changePlayer() {
        if (currentPlayer.equals(PLAYER_ONE_TOKEN)) {
            currentPlayer = PLAYER_TWO_TOKEN;
        } else {
            currentPlayer = PLAYER_ONE_TOKEN;
        }
        System.out.println("The Current Player is: " + currentPlayer);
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
    public boolean checkforTies() {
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
     * @param Starting_Row is the row the most recently performed move was put into
     * @param Starting_Col is the column the most recently performed move was put into
     * @return is a boolean, true if a winner has been declared, false if a winner hasn't been declared
     */
    public static boolean checkWinner(int Starting_Row, int Starting_Col) {
        // Use the most recent move and helper function countMatchingTokens() to see if the move has won the game
        int[][] Offsets = { // Make the following negative to go in the opposite direction
                {0, 1}, // Horizontally <- ->
                {1, 0}, // Vertically ^ V
                {1, 1}, // Diagonally \
                {1, -1} // Diagonally /
        };
        for (int OffsetIndex = 0; OffsetIndex < Offsets.length; OffsetIndex++) {
            int Row_Offset = Offsets[OffsetIndex][0];
            int Col_Offset = Offsets[OffsetIndex][1];
            int Count = 1; // starts at one because we're using a recently placed move to check
            int Matching_Forwards = countMatchingTokens(Starting_Row, Starting_Col, Row_Offset, Col_Offset);
            int Matching_Backwards = countMatchingTokens(Starting_Row, Starting_Col, -Row_Offset, -Col_Offset);
            Count = Count + Matching_Forwards + Matching_Backwards;
            if (Count >= 4) {
                return true; // Winner
            }
        }
        return false; // No winner yet
    }
    /**
     * checkWinners helper function to count the tokens that are matching
     * @param Starting_Row which row to start at when checking for tokens
     * @param Starting_Col which column to start at when checking for tokens
     * @param Row_Offset what's added to Starting_Col to check for tokens in a row
     * @param Col_Offset what's added to Starting_Row to check for tokens in a row
     * @return an integer representing the number of matching tokens
     */
    public static int countMatchingTokens(int Starting_Row, int Starting_Col, int Row_Offset, int Col_Offset) {
        int Matching_Tokens = 0;
        int Check_Row = Starting_Row + Row_Offset;
        int Check_Col = Starting_Col + Col_Offset;
        while (true) {
            // Make sure we're on the board
            if (Check_Row < 0 || Check_Row >= Connect_Four_Board.length) {
                break;
            }
            if (Check_Col < 0 || Check_Col >= Connect_Four_Board[0].length) {
                break;
            }
            if (!Connect_Four_Board[Check_Row][Check_Col].equals(Current_Player)) {
                break;
            }
            // Token matches increment count
            Matching_Tokens++;
            // step again in the direction of the offsets
            Check_Row = Check_Row + Row_Offset;
            Check_Col = Check_Col + Col_Offset;
        }
        return Matching_Tokens;
    }
    // Method to check for legality and add a token to the board

    /**
     * this function checks the legality of a move and adds the token to the board
     */
    public static void dropToken() {
        String Column;
        int Column_Choice;
        boolean Inquire = true;

        while (Inquire) {
            System.out.println("Where do you want to drop your token? (Pick a Column 1-7): ");
            Column = Player_Input.nextLine().trim();
            if (!Column.matches("[1-7]")) { // Regex: if it's not a number from 1-7
                System.out.println("Invalid Column, choose a number between 1-7");
                continue; // INVALID CHOICE: Back to beginning
            }

            // Parse answer into an integer then check if the Column is full
            Column_Choice = Integer.parseInt(Column);
            Column_Choice = Column_Choice - 1; // Adjustment: take number from human input to array index
            boolean Drop_Token_Status = columnAvailableSpace(Column_Choice); // Check if it's a legal move
            if (!Drop_Token_Status) {
                System.out.println("That column is full! Choose a different one!");
                continue; // INVALID CHOICE: Back to beginning
            }

            Inquire = false;
            for (int i = Connect_Four_Board.length - 1; i >= 0; i--) { // Starting from the bottom loop upwards
                if (Connect_Four_Board[i][Column_Choice].equals(Empty_Space)) { // if the space if empty
                    Connect_Four_Board[i][Column_Choice] = Current_Player; // Set index to current players token
                    Most_Recent_Move[0] = i; // Set the most recent move
                    Most_Recent_Move[1] = Column_Choice;
                    break; // We've added the most recent token
                }
            }
        }
    }

    /**
     * Basic gameplay loop for Connect4, done in main for testing
     * @param Args doesn't currently use any args
     */
    public void main(String[] Args) {
        startGame();
        while (!isGameOver()) {
            printBoard();
            dropToken();
            boolean Winner =  checkWinner(Most_Recent_Move[0], Most_Recent_Move[1]);
            boolean Tie = checkforTies();
            if (Winner) {
                printBoard();
                System.out.println("The winner is: " + Current_Player);
                if (Current_Player.equals("🔴")) {
                    Player_1_Wins++;
                    Player_2_Losses++;
                } else {
                    Player_1_Losses++;
                    Player_2_Wins++;
                }
                Game_Over_Status = true;
                break;
            }
            else if (Tie) {
                printBoard();
                System.out.println("Tie game!");
                Ties++;
                Game_Over_Status = true;
                break;
            }
            changePlayer();
        }
    }
}