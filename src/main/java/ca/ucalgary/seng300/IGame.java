package ca.ucalgary.seng300;

/**
 * Interface that all the games must apply
 */
public class IGame {

    /**
     * initializes the game
     */
    public void startGame(){

    }

    /**
     * The function that applies a player's move
     * @param move the object move
     * @return true if a valid move
     */
    public boolean applyMove(Object move){

    }

    /**
     * Checks if the game has ended
     * @return true if the game is ended
     */
    public boolean isGameOver(){

    }

    /**
     * @return the winner's username
     *
     */
    public String getWinner(){
        
    }



}
