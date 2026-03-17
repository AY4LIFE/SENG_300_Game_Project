package ca.ucalgary.seng300;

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



}
