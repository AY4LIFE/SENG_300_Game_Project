package ca.ucalgary.seng300;

import java.util.List;

public class TurnManager {
    private int currentTurnIndex; //index of whos turn it currently is in the lobby
    private List<String> playerOrder; // ordered list of player usernames
    private GameState gameState; //current ga,e state that the turn manager is connected to
    private int lobbyID;

    /**
     *
     * @return the username of whoever's turn it is
     */
    public String getCurrentPlayer(){

    }

    /**
     * Moves to the next player in the order
     */
    public void advanceTurn(){

    }

    /**
     * checks if it is the username players turn
     * @param username of user to check
     * @return true if it is their turn or false otherwise
     */
    public boolean isPlayerTurn(String username){

    }

    /**
     * Reset back to the first player, used at the start of a game
     */
    public void resetTurns(){

    }


    /**
     *
     * @return the integer value of how many turns have passed
     */

    public int getTurnNumber(){

    }
}
