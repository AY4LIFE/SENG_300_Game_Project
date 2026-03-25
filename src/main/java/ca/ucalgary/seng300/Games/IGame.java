package ca.ucalgary.seng300.Games;

import ca.ucalgary.seng300.GameState;package ca.ucalgary.seng300;

/**
 * Interface that all the games must apply
 */
public interface IGame {

    /**
     * initializes the game and sets yp the state, board, any specific game setup
     */
    void startGame();

    /**
     * The function that applies a player's move
     * @param move the object move
     * @return true if a valid move
     */
    boolean applyMove(Object move);

    /**
     * Checks if the game has ended
     * @return true if the game is ended
     */
    boolean isGameOver();

    /**
     * @return the winner's username or null if no user yet
     *
     */
    String getWinner();


    // additional methods that might be needed are below, might be deleted or changed in the future

    /**
     * Gets the current game state
     * @return the current GameState object
     */
    GameState getGameState();

    /**
     * Get the name of the game
     * @return the string game name (ie tic-tac-toe)
     */
    String getGameName();


    /**
     * Reset the game to the initial state to allow users to play again without creating a new game object
     */
    void resetGame();

    /**
     * Validate if a move is legal without applying it
     * @param move The move to validate
     * @param username The player attempting the move
     * @return true if move is legal, false otherwise
     */
    boolean isValidMove(Object move, String username);

    /**
     * Get a string representation of the current board state
     * Used for sending to clients
     * @return String representation of the board
     */
    String getBoardStateString();

}

