package ca.ucalgary.seng300;

import java.util.ArrayList;
import java.util.List;

public class TurnManager {
    private int currentTurnIndex; //index of whos turn it currently is in the lobby
    private List<String> playerOrder; // ordered list of player usernames
    private GameState gameState; //current ga,e state that the turn manager is connected to
    private int lobbyID;
    private int turnNumber; //additional attribute to track total # of turns

    /**
     * Constructor
     * @param lobbyID The lobby this turn manager belongs to
     * @param players List of player usernames in turn order
     * @param gameState The game state to manage
     */
    public TurnManager(int lobbyID, List<String> players, GameState gameState) {
        this.lobbyID = lobbyID;
        this.playerOrder = new ArrayList<>(players);
        this.gameState = gameState;
        this.currentTurnIndex = 0; //start at 0 to track players turn
        this.turnNumber = 0;
    }
    
    /**
     *
     * @return the username of whoever's turn it is
     */
    public String getCurrentPlayer(){
        if (playerOrder.isEmpty()) {
            return null;
        }
        return playerOrder.get(currentTurnIndex);
    }

    /**
     * Moves to the next player in the order
     */
    public void advanceTurn(){
        if (playerOrder.isEmpty()) {
            return;
        }
        currentTurnIndex = (currentTurnIndex + 1) % playerOrder.size(); //to account for if it goes over i.e. 3 players and 3 +1 mod 3 = 1
        turnNumber++;
        System.out.println("[TurnManager] Turn advanced to " + getCurrentPlayer() + " (Turn #" + turnNumber + ")");
    }

    /**
     * checks if it is the username players turn
     * @param username of user to check
     * @return true if it is their turn or false otherwise
     */
    public boolean isPlayerTurn(String username){
        if (username == null || playerOrder.isEmpty()) { //empty username or player order
            return false;
        }
        return username.equals(getCurrentPlayer());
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
